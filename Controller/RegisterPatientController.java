package Java_project.Controller;

import Java_project.View.RegisterPatientView;
import Java_project.View.LoginPatientView;
import Java_project.Model.PatientUserDAO;
import Java_project.MainApp; // Đảm bảo bạn có class này để quay lại
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class RegisterPatientController {
    private RegisterPatientView registerView;
    private PatientUserDAO patientDAO;

    public RegisterPatientController(RegisterPatientView view, PatientUserDAO dao) {
        this.registerView = view;
        this.patientDAO = dao;

        // Gắn sự kiện
        this.registerView.addLoginListener(new RegisterListener());
        this.registerView.addBackListener(e -> {
            registerView.dispose();
            // Code quay lại màn hình chính (tuỳ project của bạn)
            new MainApp().setVisible(true);
        });
    }

    class RegisterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // 1. Lấy dữ liệu
            String username = registerView.getUsername();
            String password = registerView.getUserPassword();
            String fName = registerView.getFirstName();
            String lName = registerView.getLastName();
            String dobString = registerView.getDob();
            String phone = registerView.getPhoneNumber();

            // 2. Validate
            if (username.isEmpty() || password.isEmpty() || fName.isEmpty() ||
                    lName.isEmpty() || dobString.isEmpty() || phone.isEmpty()) {
                registerView.showMessage("Vui lòng nhập đầy đủ thông tin!");
                return;
            }

            // 3. Convert ngày
            Date sqlDob = null;
            try {
                LocalDate localDate = LocalDate.parse(dobString);
                sqlDob = Date.valueOf(localDate);
            } catch (DateTimeParseException ex) {
                registerView.showMessage("Ngày sinh sai định dạng YYYY-MM-DD (VD: 2000-01-31)");
                return;
            }

            // 4. Lưu vào DB
            boolean success = patientDAO.registerPatient(username, password, fName, lName, sqlDob, phone);

            // 5. Phản hồi
            if (success) {
                registerView.showMessage("Đăng ký thành công!");
                registerView.dispose();

                // Mở màn hình đăng nhập
                LoginPatientView loginView = new LoginPatientView();
                new LoginPatientController(loginView, patientDAO);
                loginView.setVisible(true);
            } else {
                registerView.showMessage("Đăng ký thất bại (Username đã tồn tại?)");
            }
        }
    }
}