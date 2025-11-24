package Java_project.Controller;

import Java_project.View.RegisterPatientView;
import Java_project.View.LoginPatientView;
import Java_project.Model.PatientUserDAO;
import Java_project.MainApp;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterPatientController {
    private RegisterPatientView registerView;
    private PatientUserDAO patientDAO;

    public RegisterPatientController(RegisterPatientView view, PatientUserDAO dao) {
        this.registerView = view;
        this.patientDAO = dao;

        // 1. Xử lý sự kiện khi ấn nút "Register"
        this.registerView.addLoginListener(new RegisterListener());

        // 2. Xử lý nút Back (Quay lại màn hình chọn vai trò)
        this.registerView.addBackListener(e -> {
            registerView.dispose();
            SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
        });
    }

    class RegisterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = registerView.getUsername();
            String password = registerView.getUserPassword();

            // Kiểm tra nhập liệu
            if (username.trim().isEmpty() || password.trim().isEmpty()) {
                registerView.showMessage("Vui lòng nhập đầy đủ thông tin!");
                return;
            }

            // Gọi DAO để lưu vào CSDL
            boolean isSuccess = patientDAO.registerPatient(username, password);

            if (isSuccess) {
                registerView.showMessage("Đăng ký thành công! Hãy đăng nhập lại.");
                registerView.dispose(); // Đóng form đăng ký

                // Chuyển người dùng sang màn hình Đăng nhập
                SwingUtilities.invokeLater(() -> {
                    LoginPatientView loginView = new LoginPatientView();
                    new LoginPatientController(loginView, patientDAO); // Tái sử dụng controller đăng nhập
                    loginView.setVisible(true);
                });

            } else {
                registerView.showMessage("Đăng ký thất bại! Tên đăng nhập có thể đã tồn tại.");
            }
        }
    }
}