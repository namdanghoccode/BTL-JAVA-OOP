package Java_project.Controller;

import Java_project.Model.DoctorUserDAO;
import Java_project.Model.UserDAO;
import Java_project.View.LoginAdminView;
import Java_project.View.LoginDoctorView;
import Java_project.View.ReceptionDoctorView;

public class ReceptionDoctorController extends ReceptionBaseController {
    public ReceptionDoctorController(String username) {
        super(new ReceptionDoctorView());

        // 1. Khởi tạo DAO
        DoctorUserDAO doctorUserDAO = new DoctorUserDAO();
        // ... Ae cần thêm DAO nào thì tự khởi tạo

        // 2. Các Modules (code giống phần ReceptionAdminController)
        // ...

        initController();
    }

    @Override
    protected Runnable getOnLogoutAction() {
        return () -> {
            try {
                LoginDoctorView loginView = new LoginDoctorView();
                DoctorUserDAO dao = new DoctorUserDAO();
                new LoginDoctorController(loginView, dao);
                loginView.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
}
