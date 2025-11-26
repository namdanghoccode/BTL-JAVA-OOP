package Java_project.Controller;

import Java_project.Model.DoctorUserDAO;
import Java_project.Model.PatientUserDAO;
import Java_project.View.LoginDoctorView;
import Java_project.View.LoginPatientView;
import Java_project.View.ReceptionPatientView;

public class ReceptionPatientController extends ReceptionBaseController {
    public ReceptionPatientController() {
        super(new ReceptionPatientView());

        // 1. Khởi tạo các DAO

        // 2. Khởi tạo các Module

        // 3. Nối dây những thành phần liên quan đến nhau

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
