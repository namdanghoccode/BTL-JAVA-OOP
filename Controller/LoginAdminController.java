package Java_project.Controller;

import Java_project.View.LoginAdminView;
import Java_project.Model.UserDAO;

public class LoginAdminController extends LoginBaseController {
    // DAO để kiểm tra đăng nhập Admin
    private UserDAO userDAO;

    public LoginAdminController(LoginAdminView view, UserDAO dao) {
        super(view);
        this.userDAO = dao;
    }

    // Kiểm tra thông tin đăng nhập
    @Override
    protected boolean performValidation(String username, String password) {
        return userDAO.validateUser(username, password);
    }

    // Chuyển hướng khi đăng nhập thành công
    @Override
    protected void onLoginSuccess() {
        new MainAdminController();
    }
}