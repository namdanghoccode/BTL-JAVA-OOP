package Java_project.Controller;

import Java_project.Model.AppointmentDAO;
import Java_project.Model.PatientUserDAO;
import Java_project.Modules.AppointmentModule;
import Java_project.Modules.PatientUserModule;
import Java_project.View.LoginPatientView;
import Java_project.View.ReceptionPatientView;

public class MainPatientController extends MainBaseController {
    // Tên tài khoản người dùng hiện tại
    private final String currentUsername;

    // Module quản lý đặt lịch hẹn
    private AppointmentModule appointmentModule;
    // Module quản lý thông tin người dùng bệnh nhân
    private PatientUserModule patientUserModule;

    public MainPatientController(String username) {
        super(new ReceptionPatientView());
        this.currentUsername = username;

        // Khởi tạo các DAO
        PatientUserDAO patientUserDAO = new PatientUserDAO();
        AppointmentDAO appointmentDAO = new AppointmentDAO();

        // Khởi tạo và cấu hình các Module
        this.patientUserModule = new PatientUserModule(this, patientUserDAO, currentUsername);
        this.patientUserModule.initialize();

        this.appointmentModule = new AppointmentModule(this, appointmentDAO);
        this.appointmentModule.initialize();

        // Đăng ký hành động vào hệ thống menu chung
        this.patientUserModule.registerActions(actionMap, this);
        this.appointmentModule.registerActions(actionMap, this);

        initController();
    }

    // Định nghĩa hành động khi đăng xuất: Quay về màn hình Login Patient
    @Override
    protected Runnable getOnLogoutAction() {
        return () -> {
            try {
                LoginPatientView loginView = new LoginPatientView();
                PatientUserDAO dao = new PatientUserDAO();
                new LoginPatientController(loginView, dao);
                loginView.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
}