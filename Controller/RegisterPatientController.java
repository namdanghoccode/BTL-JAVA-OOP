package Java_project.Controller;

import Java_project.View.RegisterPatientView;
import Java_project.View.LoginPatientView;
import Java_project.Model.PatientUserDAO;
import Java_project.MainApp;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class RegisterPatientController {
    // View đăng ký tài khoản
    private RegisterPatientView registerView;
    // DAO xử lý thêm tài khoản mới
    private PatientUserDAO patientDAO;

    public RegisterPatientController(RegisterPatientView view, PatientUserDAO dao) {
        this.registerView = view;
        this.patientDAO = dao;

        this.registerView.addLoginListener(new RegisterListener());
        this.registerView.addBackListener(e -> {
            registerView.dispose();
            new MainApp().setVisible(true);
        });
    }

    // Lớp nội bộ xử lý logic khi nhấn nút Đăng ký
    class RegisterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = registerView.getUsername();
            String password = registerView.getUserPassword();
            String fName = registerView.getFirstName();
            String lName = registerView.getLastName();
            String dobString = registerView.getDob();
            String phone = registerView.getPhoneNumber();

            if (username.isEmpty() || password.isEmpty() || fName.isEmpty() ||
                    lName.isEmpty() || dobString.isEmpty() || phone.isEmpty()) {
                registerView.showMessage("Vui lòng nhập đầy đủ thông tin!");
                return;
            }

            Date sqlDob = null;
            try {
                LocalDate localDate = LocalDate.parse(dobString);
                sqlDob = Date.valueOf(localDate);
            } catch (DateTimeParseException ex) {
                registerView.showMessage("Ngày sinh sai định dạng YYYY-MM-DD (VD: 2000-01-31)");
                return;
            }

            boolean success = patientDAO.registerPatient(username, password, fName, lName, sqlDob, phone);

            if (success) {
                registerView.showMessage("Đăng ký thành công!");
                registerView.dispose();

                LoginPatientView loginView = new LoginPatientView();
                new LoginPatientController(loginView, patientDAO);
                loginView.setVisible(true);
            } else {
                registerView.showMessage("Đăng ký thất bại (Username đã tồn tại?)");
            }
        }
    }
}