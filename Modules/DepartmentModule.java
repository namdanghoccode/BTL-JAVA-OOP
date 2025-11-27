package Java_project.Modules;

import Java_project.Controller.*;
import Java_project.Model.DepartmentDAO;
import Java_project.View.*;
import java.util.Map;

// SỬA: Chỉ định rõ Controller
public class DepartmentModule implements IModule<ReceptionAdminController> {
    private final ReceptionAdminController mainController;
    private final DepartmentDAO dao;

    private AddDepartmentController addDepartmentController;
    private DepartmentController departmentController;
    private UpdateDepartmentView updateDepartmentView;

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
        this.departmentView = new DepartmentView();
        this.departmentController = new DepartmentController(departmentView, dao);

        this.updateDepartmentView = new UpdateDepartmentView();
        new UpdateDepartmentController(updateDepartmentView, dao, departmentController);

        this.findDepartmentView = new FindForUpdateDepartmentView();
        new FindForUpdateDepartmentController(findDepartmentView, dao, mainController);

        this.addDepartmentView = new AddDepartmentView();
        this.addDepartmentController = new AddDepartmentController(
                addDepartmentView,
                dao,
                departmentController
        );

        this.deleteDepartmentView = new DeleteDepartmentView();
    }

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