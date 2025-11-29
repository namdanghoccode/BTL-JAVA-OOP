package Java_project.Controller;

import Java_project.Model.DoctorUserDAO;
import Java_project.View.LoginDoctorView;

public class LoginDoctorController extends LoginBaseController {
    // DAO kiểm tra thông tin đăng nhập bác sĩ
    private DoctorUserDAO dao;
    // View đăng nhập bác sĩ
    private LoginDoctorView view;

    public LoginDoctorController(LoginDoctorView view, DoctorUserDAO dao) {
        super(view);
        this.view = view;
        this.dao = dao;
    }

    // Kiểm tra tính hợp lệ của username và password
    @Override
    protected boolean performValidation(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }
        return dao.validateUser(username, password);
    }

    // Xử lý khi đăng nhập thành công
    @Override
    protected void onLoginSuccess() {
        String username = view.getUsername();

        DoctorUserDAO.setCurrentUser(username, "Doctor");

        view.dispose();

        new MainDoctorController();
    }
}