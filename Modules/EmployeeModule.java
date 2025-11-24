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
    private final DepartmentController deptController; // Dependency từ Department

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
        this.infoView = new EmployeeInforView();
        this.infoController = new EmployeeInforController(infoView, empDao);

        this.addView = new AddEmployeeView();
        this.addController = new AddEmployeeController(addView, empDao, deptDao, deptController);

        this.findView = new FindIdEmployeeForUdpateView();
        new FindForUdpateEmployeeController(findView, empDao, mainController);

        this.updateEmployeeView = new UpdateEmployeeView();
        this.updateController = new UpdateEmployeeController(updateEmployeeView, empDao, deptDao, deptController);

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
            // 1. Trước khi hiện form, hãy tải lại danh sách khoa mới nhất!
            // (Lúc này dù bạn vừa thêm khoa ở Department xong, hàm này sẽ lấy được dữ liệu mới ngay)
            addController.reloadDepartmentList();

            // 2. Xóa form cũ cho sạch (tùy chọn)
            addView.clearForm();

            // 3. Giờ mới hiện form lên
            mainController.showPanelInContentArea(addView);
        });

        // Làm tương tự cho nút Update Employee nếu cần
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
