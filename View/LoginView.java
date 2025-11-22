package hospital_management.View;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Font;

public class LoginView extends JFrame {

    // 1. Components
    private JTextField userText;
    private JPasswordField userPassword;
    private JButton loginButton;
    private JLabel usernameLabel;
    private JLabel passwordLabel;

    // 2. Định nghĩa bảng màu (Constants)
    private final Color COLOR_BACKGROUND = new Color(0x2C3E50); // Xanh đen
    private final Color COLOR_LABEL = new Color(0xECF0F1);      // Trắng
    private final Color COLOR_FIELD_BG = new Color(0x34495E);   // Xanh xám
    private final Color COLOR_BUTTON = new Color(0x3498DB);      // Xanh dương
    private final Color COLOR_BUTTON_TEXT = Color.WHITE;

    // 3. Định nghĩa Font chữ (Constants)
    private final Font FONT_LABEL = new Font("Arial", Font.BOLD, 14);
    private final Font FONT_FIELD = new Font("Arial", Font.PLAIN, 14);

    public LoginView() {
        initComponents();
        styleComponents();
        layoutComponents();
        setupFrame();
    }

    // Khởi tạo các đối tượng
    private void initComponents() {
        usernameLabel = new JLabel("Username : ");
        passwordLabel = new JLabel("Password : ");
        userText = new JTextField();
        userPassword = new JPasswordField();
        loginButton = new JButton("Login");
    }

    // Styling cho các components
    private void styleComponents() {
        // Style cho Labels
        usernameLabel.setFont(FONT_LABEL);
        usernameLabel.setForeground(COLOR_LABEL);
        passwordLabel.setFont(FONT_LABEL);
        passwordLabel.setForeground(COLOR_LABEL);

        // Style cho TextFields
        userText.setFont(FONT_FIELD);
        userText.setBackground(COLOR_FIELD_BG);
        userText.setForeground(COLOR_LABEL); // Màu chữ khi gõ
        userText.setCaretColor(COLOR_LABEL); // Màu con trỏ nhấp nháy
        userText.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); // Thêm padding

        userPassword.setFont(FONT_FIELD);
        userPassword.setBackground(COLOR_FIELD_BG);
        userPassword.setForeground(COLOR_LABEL);
        userPassword.setCaretColor(COLOR_LABEL);
        userPassword.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); // Thêm padding

        // Style cho Button
        loginButton.setFont(FONT_LABEL); // Dùng font đậm
        loginButton.setBackground(COLOR_BUTTON);
        loginButton.setForeground(COLOR_BUTTON_TEXT);
        loginButton.setOpaque(true); // Cần thiết để màu nền hiển thị
        loginButton.setBorderPainted(false); // Tắt viền 3D mặc định
    }

    // Căn chỉnh vị trí cho các components
    private void layoutComponents() {
        // Căn chỉnh vị trí
        usernameLabel.setBounds(50, 70, 100, 30);
        passwordLabel.setBounds(50, 120, 100, 30);
        userText.setBounds(160, 70, 250, 30);
        userPassword.setBounds(160, 120, 250, 30);
        loginButton.setBounds(175, 190, 150, 40);

        // Thêm components vào frame
        add(usernameLabel);
        add(passwordLabel);
        add(userText);
        add(userPassword);
        add(loginButton);
    }


    // Cấu hình các thuộc tính của JFrame.
    private void setupFrame() {
        super.setTitle("Login"); // Đặt tiêu đề
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(COLOR_BACKGROUND); // Đặt màu nền chính
    }

    // Getter
    public String getUsername() {
        return userText.getText();
    }

    public String getUserPassword() {
        return new String(userPassword.getPassword());
    }

    public void addLoginListener(ActionListener actionListener) {
        loginButton.addActionListener(actionListener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}