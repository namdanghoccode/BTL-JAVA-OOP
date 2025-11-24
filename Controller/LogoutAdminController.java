package Java_project.Controller;

import Java_project.View.LoginAdminView;
import Java_project.View.LogoutAdminView;
import Java_project.View.ReceptionView;
import Java_project.Model.UserDAO;
import javax.swing.*;

public class LogoutAdminController {
    private LogoutAdminView logoutView;
    private LoginAdminView loginView;
    private ReceptionView receptionView;

    public LogoutAdminController(LogoutAdminView logoutView, ReceptionView receptionView) {
        this.logoutView = logoutView;
        this.receptionView = receptionView;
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
        this.receptionView.dispose();

        LoginAdminView loginView = new LoginAdminView();
        UserDAO dao = new UserDAO();
        new LoginAdminController(loginView, dao);

        loginView.setVisible(true);
    }
}
