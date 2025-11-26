package Java_project.View;

import javax.swing.*;
import java.awt.*;

public class RegisterPatientView extends LoginAdminView {

    // Khai báo 4 trường mới
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtDob;
    private JTextField txtPhone;

    private JLabel lblFirstName;
    private JLabel lblLastName;
    private JLabel lblDob;
    private JLabel lblPhone;

    public RegisterPatientView() {
        super(); // Gọi LoginAdminView

        this.setTitle("Patient Registration");
        this.setLoginButtonText("Register");

        // 1. Tăng chiều rộng cửa sổ lên một chút (500 -> 550) để rộng rãi hơn
        this.setSize(550, 580);
        this.setLocationRelativeTo(null); // Căn giữa màn hình

        initExtraComponents();
    }

    private void initExtraComponents() {
        // --- KHỞI TẠO ---
        lblFirstName = new JLabel("First Name:");
        lblLastName = new JLabel("Last Name:");
        lblDob = new JLabel("DOB (yyyy-mm-dd):"); // Dòng chữ dài gây lỗi
        lblPhone = new JLabel("Phone:");

        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtDob = new JTextField();
        txtPhone = new JTextField();

        // --- STYLE (Dùng lại style của cha) ---
        JLabel[] labels = {lblFirstName, lblLastName, lblDob, lblPhone};
        for (JLabel lbl : labels) {
            lbl.setFont(super.FONT_LABEL);
            lbl.setForeground(super.COLOR_LABEL);
        }

        JTextField[] fields = {txtFirstName, txtLastName, txtDob, txtPhone};
        for (JTextField txt : fields) {
            super.styleTextField(txt);
        }

        // --- CĂN CHỈNH TỌA ĐỘ (QUAN TRỌNG) ---
        // Dời cột nhập liệu sang phải: x=160 -> x=230
        // Tăng chiều rộng Label: width=100 -> width=180

        int labelX = 50;
        int fieldX = 230;       // <-- Đã sửa: Dời sang phải để tránh đè chữ
        int fieldWidth = 250;
        int labelWidth = 180;   // <-- Đã sửa: Tăng độ rộng để chứa đủ text "DOB..."
        int height = 30;
        int gap = 50;
        int startY = 150;       // Vị trí bắt đầu vẽ các trường mới

        // 1. Cập nhật lại vị trí cho Username & Password (của lớp cha) cho thẳng hàng
        // Username
        super.usernameLabel.setBounds(labelX, 50, labelWidth, height);
        super.userText.setBounds(fieldX, 50, fieldWidth, height);
        // Password
        super.passwordLabel.setBounds(labelX, 100, labelWidth, height);
        super.userPassword.setBounds(fieldX, 100, fieldWidth, height);

        // 2. Các trường mới
        // First Name
        lblFirstName.setBounds(labelX, startY, labelWidth, height);
        txtFirstName.setBounds(fieldX, startY, fieldWidth, height);

        // Last Name
        lblLastName.setBounds(labelX, startY + gap, labelWidth, height);
        txtLastName.setBounds(fieldX, startY + gap, fieldWidth, height);

        // DOB (Chỗ bị lỗi cũ)
        lblDob.setBounds(labelX, startY + gap * 2, labelWidth, height);
        txtDob.setBounds(fieldX, startY + gap * 2, fieldWidth, height);

        // Phone
        lblPhone.setBounds(labelX, startY + gap * 3, labelWidth, height);
        txtPhone.setBounds(fieldX, startY + gap * 3, fieldWidth, height);

        // 3. Nút bấm (Dời xuống dưới cùng)
        int buttonY = startY + gap * 4 + 20;
        // Căn giữa nút dựa theo giao diện mới
        super.loginButton.setBounds(fieldX, buttonY, 110, 40);
        super.backButton.setBounds(fieldX + 140, buttonY, 110, 40);

        // --- THÊM VÀO FRAME ---
        add(lblFirstName); add(txtFirstName);
        add(lblLastName); add(txtLastName);
        add(lblDob); add(txtDob);
        add(lblPhone); add(txtPhone);

        revalidate();
        repaint();
    }

    // --- GETTER ---
    public String getFirstName() { return txtFirstName.getText().trim(); }
    public String getLastName() { return txtLastName.getText().trim(); }
    public String getDob() { return txtDob.getText().trim(); }
    public String getPhoneNumber() { return txtPhone.getText().trim(); }
}