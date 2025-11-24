package Java_project.Controller;

import Java_project.View.*;
import Java_project.Model.*;
import Java_project.Modules.*;

import java.util.HashMap;
import java.util.Map;
import javax.swing.JPanel;

public class ReceptionController {
    private final ReceptionView receptionView;
    private final Map<String, Runnable> actionMap;

    private DepartmentModule departmentModule;
    private EmployeeModule employeeModule;
    private RoomModule roomModule;
    private PatientModule patientModule;

    public ReceptionController() {
        this.receptionView = new ReceptionView();
        this.actionMap = new HashMap<>();

        // 1. Khởi tạo DAOs
        EmployeeDAO employeeDAO = new EmployeeDAO();
        DepartmentDAO departmentDAO = new DepartmentDAO();
        RoomDAO roomDAO = new RoomDAO();
        PatientDAO patientDAO = new PatientDAO();

        // 2. KHỞI TẠO CÁC MODULES

        // --- 2.1 Department Module (Tạo trước) ---
        this.departmentModule = new DepartmentModule(this, departmentDAO);
        this.departmentModule.initialize();

        // --- 2.2 Employee Module (Tạo sau) ---
        this.employeeModule = new EmployeeModule(this, employeeDAO, departmentDAO, departmentModule.getController());
        this.employeeModule.initialize();

        // --- BƯỚC QUAN TRỌNG: "NỐI DÂY" ---
        // Lấy controller từ Employee bơm ngược vào Department để chức năng refresh hoạt động
        // (Yêu cầu EmployeeModule phải có hàm getAddController và getUpdateController)
        this.departmentModule.injectEmployeeDependencies(
                this.employeeModule.getAddController(),
                this.employeeModule.getUpdateController()
        );

        // --- 2.3 Room Module ---
        this.roomModule = new RoomModule(this, roomDAO);
        this.roomModule.initialize();

        // --- 2.4 Patient Module ---
        this.patientModule = new PatientModule(this, patientDAO, roomDAO, roomModule.getController());
        this.patientModule.initialize();

        // 3. ĐĂNG KÝ CÁC HÀNH ĐỘNG
        departmentModule.registerActions(actionMap, this);
        employeeModule.registerActions(actionMap, this);
        roomModule.registerActions(actionMap, this);
        patientModule.registerActions(actionMap, this);

        // 4. Logout & Navigation
        actionMap.put("Logout", this::showLogoutDialog);
        new ButtonController(receptionView.getNavigationPanel().getButtonMap(), actionMap).attachListeners();

        this.receptionView.setVisible(true);
    }

    public void showPanelInContentArea(JPanel newPanel) {
        this.receptionView.getContentPanel().showPanel(newPanel);
    }

    private void showLogoutDialog() {
        LogoutAdminView lv = new LogoutAdminView(receptionView.getFrame());
        new LogoutAdminController(lv, this.receptionView);
        lv.setVisible(true);
    }

    // Delegation Methods
    public UpdatePatientView getUpdatePatientView() { return this.patientModule.getUpdateView(); }
    public UpdateEmployeeView getUpdateEmployeeView() { return this.employeeModule.getUpdateView(); }
    public UpdateDepartmentView getUpdateDepartmentView() { return this.departmentModule.getUpdateView(); }
    public UpdateRoomView getUpdateRoomView() { return this.roomModule.getUpdateView(); }
}