package Java_project.Controller;

//import Java_project.Model.AppointmentDAO; // Import DAO
import Java_project.Model.PatientUserDAO;
//import Java_project.Modules.AppointmentModule;
import Java_project.Modules.PatientUserModule;
import Java_project.View.LoginPatientView;
import Java_project.View.ReceptionPatientView;

public class ReceptionPatientController extends ReceptionBaseController {

    private final String currentUsername;

    // Khai báo module
    //private AppointmentModule appointmentModule;
    private PatientUserModule patientUserModule;

    public ReceptionPatientController(String username) {
        super(new ReceptionPatientView());
        this.currentUsername = username;

        // 1. Khởi tạo các DAO
        PatientUserDAO patientUserDAO = new PatientUserDAO();
        //AppointmentDAO appointmentDAO = new AppointmentDAO();

        // 2. Khởi tạo các Module
        this.patientUserModule = new PatientUserModule(this, patientUserDAO, currentUsername);
        this.patientUserModule.initialize();

        //this.appointmentModule = new AppointmentModule(this, appointmentDAO);
        //this.appointmentModule.initialize();

        // 3. Đăng ký hành động từ module vào actionMap (Map này nằm ở class cha ReceptionBaseController)
        this.patientUserModule.registerActions(actionMap, this);
        //this.appointmentModule.registerActions(actionMap, this);

        // 4. Khởi chạy (Gắn listener cho menu và hiển thị)
        initController();
    }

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