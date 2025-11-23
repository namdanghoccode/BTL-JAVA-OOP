// TÊN FILE: ReceptionController.java
package Java_project.Controller;

import Java_project.View.*;
import Java_project.Model.*;

import java.util.Map;
import java.util.HashMap;
import java.util.LinkedHashMap;
import javax.swing.JButton; 
import javax.swing.JPanel; 

public class ReceptionController {
    private final ReceptionView receptionView; 
    private final Map<String, Runnable> actionMap;
    private final ButtonController buttonController;

    // Employee View
    private EmployeeInforView employeeInforView;
    private AddEmployeeView addEmployeeView;
    private DeleteEmployeeView deleteEmployeeView;
    private FindIdEmployeeForUdpateView findEmployeeView;
    private UpdateEmployeeView updateEmployeeView;

    // Employee Controller
    private EmployeeInforController employeeInforController;
    private AddEmployeeController addEmployeeController;
    private DeleteEmployeeController deleteEmployeeController;
    private FindForUdpateEmployeeController findEmployeeController;
    private UpdateEmployeeController updateEmployeeController;

    // Department View
    private DepartmentView departmentView;
    private AddDepartmentView addDepartmentView;
    private FindForUpdateDepartmentView findDepartmentView;
    private UpdateDepartmentView updateDepartmentView;
    private DeleteDepartmentView deleteDepartmentView;

    // Department Controller
    private DepartmentController departmentController;
    private AddDepartmentController addDepartmentController;
    private DeleteDepartmentController deleteDepartmentController;
    private FindForUpdateDepartmentController findDepartmentController;
    private UpdateDepartmentController updateDepartmentController;

    // Room View
    private RoomView roomView;
    private AddRoomView addRoomView;
    private FindForUpdateView fIndForUpdateView;
    private UpdateRoomView updateRoomView;
    private DeleteRoomView deleteRoomView;

    // Room Controller
    private RoomController roomController;
    private AddRoomController addRoomController;
    private FindForUpdateRoomController findForUpdateController;
    private UpdateRoomController updateRoomController;
    private DeleteRoomController deleteRoomController;

    // DAO
    private RoomDAO roomDAO;
    private EmployeeDAO employeeDAO;
    private DepartmentDAO departmentDAO;

    public ReceptionController() {
        this.receptionView = new ReceptionView();
        
        // 1. Khởi tạo DAOs
        initializeDAOs();
        
        // 2. (SỬA ĐỔI) Đảo thứ tự
        initializeModulesOrdered();
        
        // 3. Khởi tạo Action Map
        this.actionMap = new HashMap<>();
        populateEmployeeActionMap();
        populateDepartmentActionMap();
        populateRoomActionMap();
        
        // 4. Lấy Button Map từ View
        LinkedHashMap<String, JButton> buttonMap = 
            this.receptionView.getNavigationPanel().getButtonMap();
        
        // 5. Khởi tạo ButtonController
        this.buttonController = new ButtonController(buttonMap, actionMap);
        this.buttonController.attachListeners();
        
        // 6. Hiển thị
        this.receptionView.setVisible(true);
    }

    private void initializeDAOs() {
        this.employeeDAO = new EmployeeDAO();
        this.departmentDAO = new DepartmentDAO();
        this.roomDAO = new RoomDAO();
    }

    private void initializeModulesOrdered() {
        // BƯỚC 1: Khởi tạo Department Cơ bản trước (Để lấy departmentController)
        this.departmentView = new DepartmentView();
        this.departmentController = new DepartmentController(this.departmentView, this.departmentDAO);

        // BƯỚC 2: Khởi tạo Employee Modules (Lúc này đã có departmentController để truyền vào)
        this.employeeInforView = new EmployeeInforView();
        this.employeeInforController = new EmployeeInforController(this.employeeInforView, this.employeeDAO);

        this.addEmployeeView = new AddEmployeeView();
        this.addEmployeeController = new AddEmployeeController(
                this.addEmployeeView,
                this.employeeDAO,
                this.departmentDAO,
                this.departmentController // Đã có giá trị, không sợ null
        );

        this.deleteEmployeeView = new DeleteEmployeeView();
        this.deleteEmployeeController = new DeleteEmployeeController(this.deleteEmployeeView, this.employeeDAO);

        this.findEmployeeView = new FindIdEmployeeForUdpateView();
        this.findEmployeeController = new FindForUdpateEmployeeController(this.findEmployeeView, this.employeeDAO, this);

        this.updateEmployeeView = new UpdateEmployeeView();
        // QUAN TRỌNG: Chỉ khởi tạo 1 lần duy nhất ở đây
        this.updateEmployeeController = new UpdateEmployeeController(
                this.updateEmployeeView,
                this.employeeDAO,
                this.departmentDAO,
                this.departmentController // Đã có giá trị
        );

        // BƯỚC 3: Khởi tạo các Department Modules phức tạp (Cần Employee Controller)
        this.addDepartmentView = new AddDepartmentView();
        this.addDepartmentController = new AddDepartmentController(
                this.addDepartmentView,
                this.departmentDAO,
                this.departmentController,
                this.addEmployeeController,    // Đã có giá trị
                this.updateEmployeeController  // Đã có giá trị
        );

        this.deleteDepartmentView = new DeleteDepartmentView();
        this.deleteDepartmentController = new DeleteDepartmentController(
                this.deleteDepartmentView,
                this.departmentDAO,
                this.departmentController,
                this.employeeDAO,
                this.employeeInforController // Đã có giá trị
        );

        this.findDepartmentView = new FindForUpdateDepartmentView();
        this.findDepartmentController = new FindForUpdateDepartmentController(this.findDepartmentView, this.departmentDAO, this);

        this.updateDepartmentView = new UpdateDepartmentView();
        this.updateDepartmentController = new UpdateDepartmentController(this.updateDepartmentView, this.departmentDAO, this.departmentController);

        // BƯỚC 4: Khởi tạo Room Modules (Độc lập hoặc phụ thuộc ít)
        this.roomView = new RoomView();
        this.roomController = new RoomController(this.roomView, this.roomDAO);

        this.addRoomView = new AddRoomView();
        this.addRoomController = new AddRoomController(this.addRoomView, this.roomDAO, this.roomController);

        this.fIndForUpdateView = new FindForUpdateView();
        this.findForUpdateController = new FindForUpdateRoomController(this.fIndForUpdateView, this.roomDAO, this);

        this.updateRoomView = new UpdateRoomView();
        this.updateRoomController = new UpdateRoomController(this.updateRoomView, this.roomDAO, this.roomController);

        this.deleteRoomView = new DeleteRoomView();
        this.deleteRoomController = new DeleteRoomController(this.deleteRoomView, this.roomDAO, this.roomController);
    }

    private void populateEmployeeActionMap() {
        actionMap.put("All Employee Info", () -> {
            this.employeeInforController.refreshEmployeeData(); 
            showPanelInContentArea(this.employeeInforView);
        });
        actionMap.put("Add Employee", () -> {
            this.addEmployeeView.clearForm(); 
            showPanelInContentArea(this.addEmployeeView);
        });
        actionMap.put("Update Employee", () -> {
            this.findEmployeeView.clearForm(); 
            showPanelInContentArea(this.findEmployeeView);
        });
        actionMap.put("Delete Employee", () -> {
            this.deleteEmployeeView.clearForm(); 
            showPanelInContentArea(this.deleteEmployeeView);
        });
        actionMap.put("Logout", this::showLogoutDialog);
    }
    
    private void populateDepartmentActionMap() {
        actionMap.put("All Department Info", () -> {
            this.departmentController.loadData(); 
            showPanelInContentArea(this.departmentView);
        });
        actionMap.put("Add Department", () -> {
            showPanelInContentArea(this.addDepartmentView);
        });
        actionMap.put("Update Department", () -> {
            this.findDepartmentView.resetForm(); 
            showPanelInContentArea(this.findDepartmentView);
        });
        actionMap.put("Delete Department", () -> {
            this.deleteDepartmentView.resetForm(); 
            showPanelInContentArea(this.deleteDepartmentView);
        });
    }

    private void populateRoomActionMap() {
        actionMap.put("All Room Info", () -> {
            showPanelInContentArea(this.roomView);
            roomController.loadData();
        });
        actionMap.put("Add Room", () -> showPanelInContentArea(this.addRoomView));
        actionMap.put("Update Room", () -> showPanelInContentArea(this.fIndForUpdateView));
        actionMap.put("Delete Room", () -> showPanelInContentArea(this.deleteRoomView));
        actionMap.put("Logout", this::showLogoutDialog);

    }

    public void showPanelInContentArea(JPanel newPanel) {
        this.receptionView.getContentPanel().showPanel(newPanel);
    }
    
    public void showUpdateFormForEmployee(String employeeId) {
        this.updateEmployeeController.loadEmployeeData(employeeId);
        showPanelInContentArea(this.updateEmployeeView);
    }
    
    public UpdateDepartmentView getUpdateDepartmentView() {
        return this.updateDepartmentView;
    }

    public UpdateRoomView getUpdateRoomView() {
        return this.updateRoomView;
    }

    private void showLogoutDialog() {
        LogoutView lv = new LogoutView(receptionView.getFrame());
        new LogoutController(lv, this.receptionView);
        lv.setVisible(true);
    }
}