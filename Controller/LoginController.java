package Java_project.Controller;

import Java_project.View.*;
import Java_project.Controller.*;
import Java_project.Model.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
                loginView.showMessage("Đăng nhập thành công!");
                ReceptionController receptionController = new ReceptionController();
                loginView.dispose();
            } else {
                loginView.showMessage("Sai tên đăng nhập hoặc mật khẩu!");
            }
        }
    }
}
