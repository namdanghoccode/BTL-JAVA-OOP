package hospital_management.Controller;

import hospital_management.View.LoginView;
import hospital_management.View.LogoutView;
import hospital_management.View.ReceptionView;
import hospital_management.Model.UserDAO;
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

        LoginView loginView = new LoginView();
        UserDAO dao = new UserDAO();
        new LoginController(loginView, dao);

        loginView.setVisible(true);
    }
}
