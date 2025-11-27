package Java_project.Controller;

import Java_project.View.LogoutView; // Import view chung mới
import javax.swing.*;

public class LogoutController {
    private LogoutView logoutView; // Đổi kiểu dữ liệu
    private JFrame parentFrame;
    private Runnable onLogoutSuccess;

    public LogoutController(LogoutView logoutView, JFrame parentFrame, Runnable onLogoutSuccess) {
        this.logoutView = logoutView;
        this.parentFrame = parentFrame;
        this.onLogoutSuccess = onLogoutSuccess;

        initListeners();
    }

    private void initListeners() {
        // Nút Hủy
        logoutView.getBackButton().addActionListener(e -> logoutView.dispose());

        // Nút Logout
        logoutView.getQuitButton().addActionListener(e -> performLogout());
    }

    private void performLogout() {
        logoutView.dispose();

        if (parentFrame != null) {
            parentFrame.dispose();
        }

        if (onLogoutSuccess != null) {
            onLogoutSuccess.run();
        }
    }
}