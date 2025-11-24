package Java_project.Modules;

import Java_project.Controller.*;
import Java_project.Model.DepartmentDAO;
import Java_project.View.*;
import java.util.Map;

public class DepartmentModule implements IModule {
    private final ReceptionAdminController mainController;
    private final DepartmentDAO dao;

    // Cần giữ biến này để lát nữa inject Employee vào
    private AddDepartmentController addDepartmentController;

    // Public Getters
    private DepartmentController departmentController;
    private UpdateDepartmentView updateDepartmentView;

    // Internal Views
    private DepartmentView departmentView;
    private AddDepartmentView addDepartmentView;
    private FindForUpdateDepartmentView findDepartmentView;
    private DeleteDepartmentView deleteDepartmentView;

    public DepartmentModule(ReceptionAdminController mainController, DepartmentDAO dao) {
        this.mainController = mainController;
        this.dao = dao;
    }

    @Override
    public void initialize() {
        // 1. Main View & Controller
        this.departmentView = new DepartmentView();
        this.departmentController = new DepartmentController(departmentView, dao);

        // 2. Update Feature
        this.updateDepartmentView = new UpdateDepartmentView();
        new UpdateDepartmentController(updateDepartmentView, dao, departmentController);

        // 3. Find Feature
        this.findDepartmentView = new FindForUpdateDepartmentView();
        new FindForUpdateDepartmentController(findDepartmentView, dao, mainController);

        // 4. Add Feature
        this.addDepartmentView = new AddDepartmentView();

        // SỬA ĐỔI: Khởi tạo ngay lập tức với constructor 3 tham số
        this.addDepartmentController = new AddDepartmentController(
                addDepartmentView,
                dao,
                departmentController
        );

        // 5. Delete Feature
        this.deleteDepartmentView = new DeleteDepartmentView();
        // new DeleteDepartmentController(...)
    }

    // THÊM MỚI: Hàm này để MainController gọi sau khi EmployeeModule đã khởi tạo xong
    public void injectEmployeeDependencies(AddEmployeeController addEmp, UpdateEmployeeController upEmp) {
        if (this.addDepartmentController != null) {
            this.addDepartmentController.setEmployeeDependencies(addEmp, upEmp);
        }
    }

    @Override
    public void registerActions(Map<String, Runnable> actionMap, ReceptionAdminController mainController) {
        actionMap.put("All Department Info", () -> {
            departmentController.loadData();
            mainController.showPanelInContentArea(departmentView);
        });

        actionMap.put("Add Department", () -> mainController.showPanelInContentArea(addDepartmentView));

        actionMap.put("Update Department", () -> {
            findDepartmentView.resetForm();
            mainController.showPanelInContentArea(findDepartmentView);
        });

        actionMap.put("Delete Department", () -> {
            deleteDepartmentView.resetForm();
            mainController.showPanelInContentArea(deleteDepartmentView);
        });
    }

    public DepartmentController getController() { return departmentController; }
    public UpdateDepartmentView getUpdateView() { return updateDepartmentView; }
}