package Java_project.View;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Font;

public class LoginAdminView extends JFrame {
    // 1. Components
    private JTextField userText;
    private JPasswordField userPassword;
    private JButton loginButton;
    private JButton backButton;
    private JLabel usernameLabel;
    private JLabel passwordLabel;

    // 2. Định nghĩa bảng màu (Constants)
    private final Color COLOR_BACKGROUND = new Color(0x2C3E50);
    private final Color COLOR_LABEL = new Color(0xECF0F1);
    private final Color COLOR_FIELD_BG = new Color(0x34495E);
    private final Color COLOR_BUTTON_LOGIN = new Color(0x3498DB);
    private final Color COLOR_BUTTON_BACK = new Color(0xE74C3C);
    private final Color COLOR_BUTTON_TEXT = Color.WHITE;

    // 3. Định nghĩa Font chữ (Constants)
    private final Font FONT_LABEL = new Font("Arial", Font.BOLD, 14);
    private final Font FONT_FIELD = new Font("Arial", Font.PLAIN, 14);

    public LoginAdminView() {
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
        backButton = new JButton("Back");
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

        // Style cho nút Login
        loginButton.setFont(FONT_LABEL);
        loginButton.setBackground(COLOR_BUTTON_LOGIN);
        loginButton.setForeground(COLOR_BUTTON_TEXT);
        loginButton.setOpaque(true);
        loginButton.setBorderPainted(false);

        // Style cho nút Back
        backButton.setFont(FONT_LABEL);
        backButton.setBackground(COLOR_BUTTON_BACK);
        backButton.setForeground(COLOR_BUTTON_TEXT);
        backButton.setOpaque(true);
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);
    }

    // Căn chỉnh vị trí cho các components
    private void layoutComponents() {
        // Vị trí Label và Textfield
        usernameLabel.setBounds(50, 70, 100, 30);
        passwordLabel.setBounds(50, 120, 100, 30);
        userText.setBounds(160, 70, 250, 30);
        userPassword.setBounds(160, 120, 250, 30);

        // Cập nhật vị trí nút: Chia đôi không gian để chứa 2 nút
        loginButton.setBounds(160, 190, 110, 40); // Nút Login nhỏ lại chút và dịch sang trái
        backButton.setBounds(300, 190, 110, 40);  // Nút Back nằm bên phải

        add(usernameLabel);
        add(passwordLabel);
        add(userText);
        add(userPassword);
        add(loginButton);
        add(backButton); // <--- Thêm vào Frame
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

    // Setter
    public void setLoginButtonText(String text) {
        loginButton.setText(text);
    }

    public void addLoginListener(ActionListener actionListener) {
        loginButton.addActionListener(actionListener);
    }

    public void addBackListener(ActionListener actionListener) {
        backButton.addActionListener(actionListener);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}