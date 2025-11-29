package Java_project.Controller;

import Java_project.View.*;
import Java_project.Model.*;
import Java_project.Modules.*;

// MainAdmin còn đóng vai trò là người điều phối (điều phối khi mình ấn nút thì file View của nút sẽ được hiện lên tương ứng) - Mediator Design Patter
public class MainAdminController extends MainBaseController {
    // Các module quản lý từng chức năng của Adminn (Modular Design Pattern)
    private DepartmentModule departmentModule;
    private EmployeeModule employeeModule;
    private RoomModule roomModule;
    private PatientModule patientModule;

    public MainAdminController() {
        super(new ReceptionAdminView());

        // Khởi tạo các DAO
        EmployeeDAO employeeDAO = new EmployeeDAO();
        DepartmentDAO departmentDAO = new DepartmentDAO();
        RoomDAO roomDAO = new RoomDAO();
        PatientDAO patientDAO = new PatientDAO();

        // Khởi tạo và thiết lập dependency giữa các Modules
        this.departmentModule = new DepartmentModule(this, departmentDAO, employeeDAO);
        this.departmentModule.initialize();

        this.employeeModule = new EmployeeModule(this, employeeDAO, departmentDAO, departmentModule.getController());
        this.employeeModule.initialize();

        this.departmentModule.injectEmployeeDependencies(
                this.employeeModule.getAddController(),
                this.employeeModule.getUpdateController(),
                this.employeeModule.getInfoController()
        );

        this.roomModule = new RoomModule(this, roomDAO);
        this.roomModule.initialize();

        this.patientModule = new PatientModule(this, patientDAO, roomDAO, roomModule.getController());
        this.patientModule.initialize();

        // Đăng ký hành động vào menu chính
        departmentModule.registerActions(actionMap, this);
        employeeModule.registerActions(actionMap, this);
        roomModule.registerActions(actionMap, this);
        patientModule.registerActions(actionMap, this);

        initController();
    }

    // Định nghĩa hành động đăng xuất: Quay về màn hình Login Admin
    @Override
    protected Runnable getOnLogoutAction() {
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

    // Các phương thức getter hỗ trợ truy cập View từ bên ngoài
    public UpdatePatientView getUpdatePatientView() { return this.patientModule.getUpdateView(); }
    public UpdateEmployeeView getUpdateEmployeeView() { return this.employeeModule.getUpdateView(); }
    public UpdateDepartmentView getUpdateDepartmentView() { return this.departmentModule.getUpdateView(); }
    public UpdateRoomView getUpdateRoomView() { return this.roomModule.getUpdateView(); }
}