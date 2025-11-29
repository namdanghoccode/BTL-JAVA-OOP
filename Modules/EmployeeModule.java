package Java_project.Modules;

import Java_project.Controller.*;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.DepartmentDAO;
import Java_project.View.*;
import java.util.Map;

public class EmployeeModule implements IModule<MainAdminController> {
    // Controller điều phối giao diện Admin
    private final MainAdminController mainController;
    // Đối tượng xử lý dữ liệu nhân viên
    private final EmployeeDAO empDao;
    // Đối tượng xử lý dữ liệu phòng ban
    private final DepartmentDAO deptDao;
    // Controller quản lý phòng ban (để lấy danh sách phòng ban khi thêm nhân viên)
    private final DepartmentController deptController;

    // Các thành phần View và Controller nội bộ
    private UpdateEmployeeView updateEmployeeView;
    private EmployeeInforController infoController;
    private AddEmployeeController addController;
    private UpdateEmployeeController updateController;

    private EmployeeInforView infoView;
    private AddEmployeeView addView;
    private FindIdEmployeeForUdpateView findView;
    private DeleteEmployeeView deleteView;

    public EmployeeModule(MainAdminController mainController, EmployeeDAO empDao, DepartmentDAO deptDao, DepartmentController deptController) {
        this.mainController = mainController;
        this.empDao = empDao;
        this.deptDao = deptDao;
        this.deptController = deptController;
    }

    // Khởi tạo các thành phần quản lý nhân viên
    @Override
    public void initialize() {
        this.infoView = new EmployeeInforView();
        this.infoController = new EmployeeInforController(infoView, empDao);

        this.addView = new AddEmployeeView();
        this.addController = new AddEmployeeController(addView, empDao, deptDao, deptController);

        this.findView = new FindIdEmployeeForUdpateView();
        this.updateEmployeeView = new UpdateEmployeeView();
        new FindForUdpateEmployeeController(findView, updateEmployeeView, empDao);

        this.updateController = new UpdateEmployeeController(updateEmployeeView, empDao, deptDao, deptController);

        this.deleteView = new DeleteEmployeeView();
        new DeleteEmployeeController(deleteView, empDao);
    }

    // Gán hành động chuyển màn hình cho các nút quản lý nhân viên
    @Override
    public void registerActions(Map<String, Runnable> actionMap, MainAdminController mainController) {
        actionMap.put("All Employee Info", () -> {
            infoController.refreshEmployeeData();
            mainController.showPanelInContentArea(infoView);
        });

        actionMap.put("Add Employee", () -> {
            addController.reloadDepartmentList();
            addView.clearForm();
            mainController.showPanelInContentArea(addView);
        });

        actionMap.put("Update Employee", () -> {
            updateController.reloadDepartmentList();
            findView.clearForm();
            mainController.showPanelInContentArea(findView);
        });

        actionMap.put("Delete Employee", () -> {
            deleteView.clearForm();
            mainController.showPanelInContentArea(deleteView);
        });
    }

    public UpdateEmployeeView getUpdateView() { return updateEmployeeView; }
    public AddEmployeeController getAddController() { return addController; }
    public UpdateEmployeeController getUpdateController() { return updateController; }
    public EmployeeInforController getInfoController() { return infoController; }
}