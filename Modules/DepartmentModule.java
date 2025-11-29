package Java_project.Modules;

import Java_project.Controller.*;
import Java_project.Model.DepartmentDAO;
import Java_project.Model.EmployeeDAO;
import Java_project.View.*;
import java.util.Map;

public class DepartmentModule implements IModule<MainAdminController> {
    // Controller điều phối giao diện Admin
    private final MainAdminController mainController;
    // Đối tượng xử lý dữ liệu phòng ban
    private final DepartmentDAO departmentDAO;
    // Đối tượng xử lý dữ liệu nhân viên (dùng khi xóa phòng ban)
    private final EmployeeDAO employeeDAO;

    // Các Controller và View quản lý phòng ban
    private DepartmentController departmentController;
    private AddDepartmentController addDepartmentController;
    private FindForUpdateDepartmentController findForUpdateDepartmentController;
    private UpdateDepartmentController updateDepartmentController;
    private DeleteDepartmentController deleteDepartmentController;

    private DepartmentView departmentView;
    private AddDepartmentView addDepartmentView;
    private UpdateDepartmentView updateDepartmentView;
    private DeleteDepartmentView deleteDepartmentView;
    private FindForUpdateDepartmentView findForUpdateView;

    public DepartmentModule(MainAdminController mainController, DepartmentDAO departmentDAO, EmployeeDAO employeeDAO) {
        this.mainController = mainController;
        this.departmentDAO = departmentDAO;
        this.employeeDAO = employeeDAO;
    }

    // Khởi tạo các thành phần quản lý phòng ban
    @Override
    public void initialize() {
        this.departmentView = new DepartmentView();
        this.departmentController = new DepartmentController(departmentView, departmentDAO);

        this.addDepartmentView = new AddDepartmentView();
        this.addDepartmentController = new AddDepartmentController(addDepartmentView, departmentDAO, departmentController);

        this.findForUpdateView = new FindForUpdateDepartmentView();
        this.findForUpdateDepartmentController = new FindForUpdateDepartmentController(findForUpdateView, departmentDAO, mainController);

        this.updateDepartmentView = new UpdateDepartmentView();
        this.updateDepartmentController = new UpdateDepartmentController(updateDepartmentView, departmentDAO, departmentController);

        this.deleteDepartmentView = new DeleteDepartmentView();
    }

    // Cung cấp dependencies cần thiết cho chức năng xóa (được gọi từ Controller chính)
    public void injectEmployeeDependencies(AddEmployeeController addEmpCtrl,
                                           UpdateEmployeeController updateEmpCtrl,
                                           EmployeeInforController empInfoCtrl) {
        this.deleteDepartmentController = new DeleteDepartmentController(
                deleteDepartmentView,
                departmentDAO,
                departmentController,
                employeeDAO,
                empInfoCtrl
        );
    }

    // Gán hành động chuyển màn hình cho các nút quản lý phòng ban
    @Override
    public void registerActions(Map<String, Runnable> actionMap, MainAdminController mainController) {
        actionMap.put("All Department Info", () -> {
            departmentController.loadData();
            mainController.showPanelInContentArea(departmentView);
        });

        actionMap.put("Add Department", () -> {
            mainController.showPanelInContentArea(addDepartmentView);
        });

        actionMap.put("Update Department", () -> {
            findForUpdateView.resetForm();
            mainController.showPanelInContentArea(findForUpdateView);
        });

        actionMap.put("Delete Department", () -> {
            deleteDepartmentView.resetForm();
            mainController.showPanelInContentArea(deleteDepartmentView);
        });
    }

    public DepartmentController getController() { return departmentController; }
    public UpdateDepartmentView getUpdateView() { return updateDepartmentView; }
}