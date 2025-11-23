package Java_project.Controller;

import Java_project.View.*;
import Java_project.Model.*;
import Java_project.Pattern.*;

import java.util.Map;
import java.util.HashMap;
import java.util.LinkedHashMap;
import javax.swing.JButton;
import javax.swing.JPanel;

public class ReceptionController {
    private final ReceptionView receptionView;
    private final Map<String, Runnable> actionMap;
    private ButtonController buttonController;

    // --- Module Patient (Views) ---
    private PatientView patientView;
    private AddPatientView addPatientView;
    private FindForUpdatePatientView findForUpdatePatientView;
    private UpdatePatientView updatePatientView;
    private PatientDischargeView patientDischargeView;

    // --- Module Patient (Controllers) ---
    private PatientController patientController;
    private AddPatientController addPatientController;
    private FindForUpdatePatientController findForUpdatePatientController;
    private UpdatePatientController updatePatientController;
    private PatientDischargeController patientDischargeController;

    // --- Employee Modules ---
    private EmployeeInforView employeeInforView;
    private AddEmployeeView addEmployeeView;
    private FindIdEmployeeForUdpateView findEmployeeView;
    private UpdateEmployeeView updateEmployeeView;
    private DeleteEmployeeView deleteEmployeeView;

    private EmployeeInforController employeeInforController;
    private AddEmployeeController addEmployeeController;
    private DeleteEmployeeController deleteEmployeeController;
    private FindForUdpateEmployeeController findEmployeeController;
    private UpdateEmployeeController updateEmployeeController;

    // --- Department Modules ---
    private DepartmentView departmentView;
    private AddDepartmentView addDepartmentView;
    private FindForUpdateDepartmentView findDepartmentView;
    private DeleteDepartmentView deleteDepartmentView;
    private UpdateDepartmentView updateDepartmentView;

    private DepartmentController departmentController;
    private AddDepartmentController addDepartmentController;
    private DeleteDepartmentController deleteDepartmentController;
    private FindForUpdateDepartmentController findDepartmentController;
    private UpdateDepartmentController updateDepartmentController;

    // --- Room Modules ---
    private RoomView roomView;
    private AddRoomView addRoomView;
    private FindForUpdateView fIndForUpdateView;
    private UpdateRoomView updateRoomView;
    private DeleteRoomView deleteRoomView;

    private RoomController roomController;
    private AddRoomController addRoomController;
    private FindForUpdateRoomController findForUpdateController;
    private UpdateRoomController updateRoomController;
    private DeleteRoomController deleteRoomController;

    // DAO
    private final RoomDAO roomDAO;
    private final EmployeeDAO employeeDAO;
    private final DepartmentDAO departmentDAO;
    private final PatientDAO patientDAO; // Thêm PatientDAO

    public ReceptionController() {
        this.receptionView = new ReceptionView();

        // 1. Khởi tạo DAOs
        this.employeeDAO = new EmployeeDAO();
        this.departmentDAO = new DepartmentDAO();
        this.roomDAO = new RoomDAO();
        this.patientDAO = new PatientDAO(); // Khởi tạo PatientDAO

        // 2. GỌI FACTORY ĐỂ KHỞI TẠO CÁC MODULES
        ReceptionModuleFactory.configureModules(this, employeeDAO, departmentDAO, roomDAO, patientDAO);

        // 3. Setup Logic điều hướng
        this.actionMap = new HashMap<>();
        populateActionMaps();

        // 4. Gắn Button Controller
        setupNavigation();

        // 5. Hiển thị
        this.receptionView.setVisible(true);
    }

    // --- Helper Methods ---
    private void populateActionMaps() {
        populateEmployeeActionMap();
        populateDepartmentActionMap();
        populateRoomActionMap();
        populatePatientActionMap(); // Thêm hàm này
    }

    private void setupNavigation() {
        LinkedHashMap<String, JButton> buttonMap = this.receptionView.getNavigationPanel().getButtonMap();
        this.buttonController = new ButtonController(buttonMap, actionMap);
        this.buttonController.attachListeners();
    }

    // --- Setters (Dependency Injection) ---
    public void setDepartmentModule(DepartmentController dc, DepartmentView dv) {
        this.departmentController = dc;
        this.departmentView = dv;
    }

    public void setEmployeeModules(EmployeeInforController ic, EmployeeInforView iv,
                                   AddEmployeeController ac, AddEmployeeView av,
                                   DeleteEmployeeController dc, DeleteEmployeeView dv,
                                   FindForUdpateEmployeeController fc, FindIdEmployeeForUdpateView fv,
                                   UpdateEmployeeController uc, UpdateEmployeeView uv) {
        this.employeeInforController = ic;
        this.employeeInforView = iv;
        this.addEmployeeController = ac;
        this.addEmployeeView = av;
        this.deleteEmployeeController = dc;
        this.deleteEmployeeView = dv;
        this.findEmployeeController = fc;
        this.findEmployeeView = fv;
        this.updateEmployeeController = uc;
        this.updateEmployeeView = uv;
    }

    public void setDepartmentAdvancedModules(AddDepartmentController ac, AddDepartmentView av,
                                             DeleteDepartmentController dc, DeleteDepartmentView dv,
                                             FindForUpdateDepartmentController fc, FindForUpdateDepartmentView fv,
                                             UpdateDepartmentController uc, UpdateDepartmentView uv) {
        this.addDepartmentController = ac;
        this.addDepartmentView = av;
        this.deleteDepartmentController = dc;
        this.deleteDepartmentView = dv;
        this.findDepartmentController = fc;
        this.findDepartmentView = fv;
        this.updateDepartmentController = uc;
        this.updateDepartmentView = uv;
    }

    public void setRoomModules(RoomController rc, RoomView rv,
                               AddRoomController ac, AddRoomView av,
                               FindForUpdateRoomController fc, FindForUpdateView fv,
                               UpdateRoomController uc, UpdateRoomView uv,
                               DeleteRoomController dc, DeleteRoomView dv) {
        this.roomController = rc;
        this.roomView = rv;
        this.addRoomController = ac;
        this.addRoomView = av;
        this.findForUpdateController = fc;
        this.fIndForUpdateView = fv;
        this.updateRoomController = uc;
        this.updateRoomView = uv;
        this.deleteRoomController = dc;
        this.deleteRoomView = dv;
    }

    // [MỚI] Setter cho Patient Modules
    public void setPatientModules(PatientController pc, PatientView pv,
                                  AddPatientController ac, AddPatientView av,
                                  FindForUpdatePatientController fc, FindForUpdatePatientView fv,
                                  UpdatePatientController uc, UpdatePatientView uv,
                                  PatientDischargeController dc, PatientDischargeView dv) {
        this.patientController = pc;
        this.patientView = pv;
        this.addPatientController = ac;
        this.addPatientView = av;
        this.findForUpdatePatientController = fc;
        this.findForUpdatePatientView = fv;
        this.updatePatientController = uc;
        this.updatePatientView = uv;
        this.patientDischargeController = dc;
        this.patientDischargeView = dv;
    }

    // --- Logic Action Map ---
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
        actionMap.put("Add Department", () -> showPanelInContentArea(this.addDepartmentView));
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
            roomController.loadData();
            showPanelInContentArea(this.roomView);
        });
        actionMap.put("Add Room", () -> showPanelInContentArea(this.addRoomView));
        actionMap.put("Update Room", () -> showPanelInContentArea(this.fIndForUpdateView));
        actionMap.put("Delete Room", () -> showPanelInContentArea(this.deleteRoomView));
    }

    // [MỚI] Action Map cho Patient
    private void populatePatientActionMap() {
        actionMap.put("All Patient Info", () -> {
            patientController.loadData();
            showPanelInContentArea(this.patientView);
        });
        actionMap.put("Add Patient", () -> {
            // Reset form nếu cần (giả sử AddPatientView có hàm reset)
            showPanelInContentArea(this.addPatientView);
        });
        actionMap.put("Update Patient Info", () -> {
            findForUpdatePatientView.resetForm();
            showPanelInContentArea(this.findForUpdatePatientView);
        });
        actionMap.put("Patient Discharge", () -> {
            patientDischargeView.resetForm();
            showPanelInContentArea(this.patientDischargeView);
        });
    }

    public void showPanelInContentArea(JPanel newPanel) {
        this.receptionView.getContentPanel().showPanel(newPanel);
    }

    private void showLogoutDialog() {
        LogoutView lv = new LogoutView(receptionView.getFrame());
        new LogoutController(lv, this.receptionView);
        lv.setVisible(true);
    }

    // --- Getters ---
    public UpdateEmployeeView getUpdateEmployeeView() { return this.updateEmployeeView; }
    public UpdateDepartmentView getUpdateDepartmentView() { return this.updateDepartmentView; }
    public UpdateRoomView getUpdateRoomView() { return this.updateRoomView; }

    // [MỚI] Getter cho Patient Update View (FindForUpdatePatientController cần cái này)
    public UpdatePatientView getUpdatePatientView() { return this.updatePatientView; }
}