package Java_project.Controller;

import Java_project.Model.DoctorUserDAO;
import Java_project.View.LoginDoctorView;
import Java_project.View.ReceptionDoctorView;

public class LoginDoctorController extends LoginBaseController {
    private DoctorUserDAO dao;

    // Constructor
    public LoginDoctorController(LoginDoctorView view, DoctorUserDAO dao) {
        super(view); // Gọi constructor của cha để gắn sự kiện Login và Back
        this.dao = dao;
    }

    @Override
    protected boolean performValidation(String username, String password) {
        // Kiểm tra rỗng (nếu cần, hoặc để DAO lo)
        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }
        // Gọi DAO để kiểm tra trong database
        return dao.validateUser(username, password);
    }

    @Override
    protected void onLoginSuccess() {
        ReceptionDoctorView receptionDoctorView = new ReceptionDoctorView();
        receptionDoctorView.setVisible(true);
        this.view.dispose();
    }
}