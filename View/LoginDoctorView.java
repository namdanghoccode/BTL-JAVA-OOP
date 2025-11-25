package Java_project.View;

import javax.swing.*;

public class LoginDoctorView extends LoginAdminView {
    public LoginDoctorView() {
        super();
        this.setTitle("Doctor Login");
    }

    // Hàm hiển thị thông báo dùng chung
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
