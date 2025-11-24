package Java_project.Controller;

import Java_project.View.LoginAdminView;
import Java_project.Model.UserDAO;
import Java_project.Controller.ReceptionController; // Giả sử bạn đã có file này

public class LoginAdminController extends LoginBaseController {
    private UserDAO userDAO;

    public LoginAdminController(LoginAdminView view, UserDAO dao) {
        super(view); // Gọi constructor của class cha để thiết lập giao diện
        this.userDAO = dao;
    }

    @Override
    protected boolean performValidation(String username, String password) {
        // Sử dụng UserDAO của Admin
        return userDAO.validateUser(username, password);
    }

    @Override
    protected void onLoginSuccess() {
        // Mở màn hình Reception
        new ReceptionController();
    }
}