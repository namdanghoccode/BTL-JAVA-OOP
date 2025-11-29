package Java_project.Controller;

import Java_project.View.LogoutView;
import javax.swing.*;

public class LogoutController {
    // View xác nhận đăng xuất
    private LogoutView logoutView;
    // Frame cha cần đóng khi đăng xuất
    private JFrame parentFrame;
    // Hành động cần thực hiện sau khi đăng xuất thành công
    private Runnable onLogoutSuccess;

    public LogoutController(LogoutView logoutView, JFrame parentFrame, Runnable onLogoutSuccess) {
        this.logoutView = logoutView;
        this.parentFrame = parentFrame;
        this.onLogoutSuccess = onLogoutSuccess;

        initListeners();
    }

    // Gán sự kiện cho các nút
    private void initListeners() {
        logoutView.getBackButton().addActionListener(e -> logoutView.dispose());

        logoutView.getQuitButton().addActionListener(e -> performLogout());
    }

    // Thực hiện quy trình đăng xuất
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