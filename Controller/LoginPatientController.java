package Java_project.Controller;

import Java_project.View.LoginPatientView;
import Java_project.Model.PatientUserDAO;

public class LoginPatientController extends LoginBaseController {
    // DAO xử lý xác thực tài khoản bệnh nhân
    private PatientUserDAO patientDAO;

    public LoginPatientController(LoginPatientView view, PatientUserDAO dao) {
        super(view);
        this.patientDAO = dao;
    }

    // Kiểm tra thông tin đăng nhập user/pass
    @Override
    protected boolean performValidation(String username, String password) {
        return patientDAO.validateUser(username, password);
    }

    // Chuyển hướng sang màn hình chính của bệnh nhân khi đăng nhập thành công
    @Override
    protected void onLoginSuccess() {
        String currentUsername = view.getUsername();
        new MainPatientController(currentUsername);
        view.dispose();
    }
}