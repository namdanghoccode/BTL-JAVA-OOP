package Java_project.Modules;

import Java_project.Controller.*;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.DepartmentDAO;
import Java_project.View.*;
import java.util.Map;

public class EmployeeModule implements IModule {
    private final ReceptionAdminController mainController;
    private final EmployeeDAO empDao;
    private final DepartmentDAO deptDao;
    private final DepartmentController deptController;

    // Public Getters
    private UpdateEmployeeView updateEmployeeView;
    private EmployeeInforController infoController;
    private AddEmployeeController addController;
    private UpdateEmployeeController updateController;

    // Internal Views
    private EmployeeInforView infoView;
    private AddEmployeeView addView;
    private FindIdEmployeeForUdpateView findView;
    private DeleteEmployeeView deleteView;

    public EmployeeModule(ReceptionAdminController mainController, EmployeeDAO empDao, DepartmentDAO deptDao, DepartmentController deptController) {
        this.mainController = mainController;
        this.empDao = empDao;
        this.deptDao = deptDao;
        this.deptController = deptController;
    }

    @Override
    public void initialize() {
        // 1. Quản lý thông tin (List)
        this.infoView = new EmployeeInforView();
        this.infoController = new EmployeeInforController(infoView, empDao);

        // 2. Thêm nhân viên (Add)
        this.addView = new AddEmployeeView();
        this.addController = new AddEmployeeController(addView, empDao, deptDao, deptController);

        // 3. Cập nhật nhân viên (Update) - PHẦN NÀY ĐÃ SỬA
        this.findView = new FindIdEmployeeForUdpateView();

        // [QUAN TRỌNG] Phải khởi tạo updateEmployeeView TRƯỚC khi tạo FindController
        this.updateEmployeeView = new UpdateEmployeeView();

        // [SỬA LỖI] Truyền đúng thứ tự: (FindView, UpdateView, DAO)
        // Không truyền mainController vào đây nữa vì Controller này tự xử lý chuyển panel
        new FindForUdpateEmployeeController(findView, updateEmployeeView, empDao);

        // Khởi tạo UpdateController cho logic lưu sau khi sửa
        this.updateController = new UpdateEmployeeController(updateEmployeeView, empDao, deptDao, deptController);

        // 4. Xóa nhân viên (Delete)
        this.deleteView = new DeleteEmployeeView();
        new DeleteEmployeeController(deleteView, empDao);
    }

    @Override
    public void registerActions(Map<String, Runnable> actionMap, ReceptionAdminController mainController) {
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