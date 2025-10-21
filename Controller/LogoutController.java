package Java_project.Controller;

import Java_project.View.LoginView;
import Java_project.View.LogoutView;
import Java_project.View.ReceptionView;
import Java_project.Model.UserDAO;
import javax.swing.*;

public class LogoutController {
    private LogoutView logoutView;
    private LoginView loginView;
    private ReceptionView receptionView;

    public LogoutController(LogoutView logoutView, ReceptionView receptionView) {
        this.logoutView = logoutView;
        this.receptionView = receptionView;
        initListeners();
    }

    public void initListeners() {
       JButton quitButton = this.logoutView.getQuitButton();
       quitButton.addActionListener(e -> performLogout());

       JButton backButton = this.logoutView.getBackButton();
       backButton.addActionListener(e -> hideLogoutDialog());
    }

    public void hideLogoutDialog() {
        this.logoutView.dispose();
    }

    public void performLogout() {
        this.logoutView.dispose();
        this.receptionView.dispose();

        LoginView loginView = new LoginView();
        UserDAO dao = new UserDAO();
        new LoginController(loginView, dao);

        loginView.setVisible(true);
    }
}
