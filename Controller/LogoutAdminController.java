package Java_project.Controller;

import Java_project.View.LoginAdminView;
import Java_project.View.LogoutAdminView;
import Java_project.View.ReceptionAdminView;
import Java_project.Model.UserDAO;
import javax.swing.*;

public class LogoutAdminController {
    private LogoutAdminView logoutView;
    private LoginAdminView loginView;
    private ReceptionAdminView receptionAdminView;

    public LogoutAdminController(LogoutAdminView logoutView, ReceptionAdminView receptionAdminView) {
        this.logoutView = logoutView;
        this.receptionAdminView = receptionAdminView;
        initListeners();
    }

    // Tạo ra các trình lắng nghe
    public void initListeners() {
       JButton quitButton = this.logoutView.getQuitButton();
       quitButton.addActionListener(e -> performLogout());

       JButton backButton = this.logoutView.getBackButton();
       backButton.addActionListener(e -> hideLogoutDialog());
    }

    // Ẩn dialog Logout
    public void hideLogoutDialog() {
        this.logoutView.dispose();
    }

    // Thực hiện hành động Log out
    public void performLogout() {
        this.logoutView.dispose();
        this.receptionAdminView.dispose();

        LoginAdminView loginView = new LoginAdminView();
        UserDAO dao = new UserDAO();
        new LoginAdminController(loginView, dao);

        loginView.setVisible(true);
    }
}
