package hospital_management.Controller;

import hospital_management.View.*;
import hospital_management.Model.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;

public class LoginController {
    private LoginView loginView;
    private UserDAO userDAO;

    public LoginController(LoginView view, UserDAO dao) {
        this.loginView = view;
        this.userDAO = dao;

        // Gán trình xử lý sự kiện từ Controller cho nút login của View
        this.loginView.addLoginListener(new LoginListener());
    }

    // Lớp nội (inner class) để xử lý sự kiện click nút login
    class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = loginView.getUsername();
            String password = loginView.getUserPassword();

            // Gọi DAO để kiểm tra thông tin
            boolean isValid = userDAO.validateUser(username, password);

            // Dựa vào kết quả, yêu cầu View hiển thị thông báo
            if (isValid) {
                // SỬA LỖI HIỂN THỊ: Đảm bảo mọi thao tác UI phức tạp chạy trên EDT
                SwingUtilities.invokeLater(() -> {
                    
                    loginView.showMessage("Đăng nhập thành công!");
                    
                    // 1. Khởi tạo và hiển thị ReceptionView
                    new ReceptionController();
                    
                    // 2. Đóng cửa sổ LoginView (Chỉ gọi một lần)
                    loginView.dispose();
                });

            } else {
                loginView.showMessage("Wrong username or password!");
            }
        }
    }
}