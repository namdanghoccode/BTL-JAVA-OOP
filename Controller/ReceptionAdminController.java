package Java_project.Controller;

import Java_project.View.*;
import Java_project.Model.*;
import Java_project.Modules.*;

public class ReceptionAdminController extends ReceptionBaseController {
    private DepartmentModule departmentModule;
    private EmployeeModule employeeModule;
    private RoomModule roomModule;
    private PatientModule patientModule;

    public ReceptionAdminController() {
        super(new ReceptionAdminView());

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

        // 4. Khởi chạy Controller (Tự động gắn nút Logout và hiển thị)
        initController();
    }

    // Thay vì showLogoutDialog, chúng ta override getOnLogoutAction
    @Override
    protected Runnable getOnLogoutAction() {
        // Trả về hành động: Mở màn hình đăng nhập Admin sau khi logout thành công
        return () -> {
            try {
                LoginAdminView loginView = new LoginAdminView();
                UserDAO dao = new UserDAO();
                new LoginAdminController(loginView, dao);
                loginView.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }

    // Delegation Methods
    public UpdatePatientView getUpdatePatientView() { return this.patientModule.getUpdateView(); }
    public UpdateEmployeeView getUpdateEmployeeView() { return this.employeeModule.getUpdateView(); }
    public UpdateDepartmentView getUpdateDepartmentView() { return this.departmentModule.getUpdateView(); }
    public UpdateRoomView getUpdateRoomView() { return this.roomModule.getUpdateView(); }
}