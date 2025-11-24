package Java_project.Controller;

import Java_project.View.*;
import Java_project.Model.*;
import Java_project.MainApp; // Import MainApp để gọi lại nó

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;

public class LoginAdminController {
    private LoginAdminView loginView;
    private UserDAO userDAO;

    public LoginAdminController(LoginAdminView view, UserDAO dao) {
        this.loginView = view;
        this.userDAO = dao;

        // Listener cho nút Login
        this.loginView.addLoginListener(new LoginListener());

        // Listener cho nút Back (Mới)
        this.loginView.addBackListener(e -> {
            // 1. Đóng cửa sổ Login
            loginView.dispose();

            // 2. Mở lại màn hình MainApp (Chọn vai trò)
            SwingUtilities.invokeLater(() -> {
                new MainApp().setVisible(true);
            });
        });
    }

    class LoginListener implements ActionListener {
        private boolean isProcessing = false;

        @Override
        public void actionPerformed(ActionEvent e) {
            if (isProcessing) return;
            isProcessing = true;

            String username = loginView.getUsername();
            String password = loginView.getUserPassword();

            boolean isValid = userDAO.validateUser(username, password);

            if (isValid) {
                SwingUtilities.invokeLater(() -> {
                    loginView.showMessage("Đăng nhập thành công!");
                    new ReceptionController();
                    loginView.dispose();
                });
            } else {
                loginView.showMessage("Sai tên đăng nhập hoặc mật khẩu!");
                isProcessing = false;
            }
        }
    }
}