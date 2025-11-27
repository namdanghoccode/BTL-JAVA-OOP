package Java_project.View;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Font;

public class LoginAdminView extends JFrame {
    // 1. Components (Đổi thành protected để lớp con truy cập được)
    protected JTextField userText;
    protected JPasswordField userPassword;
    protected JButton loginButton;
    protected JButton backButton;
    protected JLabel usernameLabel;
    protected JLabel passwordLabel;

    // 2. Định nghĩa bảng màu (Đổi thành protected)
    protected final Color COLOR_BACKGROUND = new Color(0x2C3E50);
    protected final Color COLOR_LABEL = new Color(0xECF0F1);
    protected final Color COLOR_FIELD_BG = new Color(0x34495E);
    protected final Color COLOR_BUTTON_LOGIN = new Color(0x3498DB);
    protected final Color COLOR_BUTTON_BACK = new Color(0xE74C3C);
    protected final Color COLOR_BUTTON_TEXT = Color.WHITE;

    // 3. Định nghĩa Font chữ (Đổi thành protected)
    protected final Font FONT_LABEL = new Font("Arial", Font.BOLD, 14);
    protected final Font FONT_FIELD = new Font("Arial", Font.PLAIN, 14);

    public LoginAdminView() {
        initComponents();
        styleComponents();
        layoutComponents();
        setupFrame();
    }

    // Khởi tạo các đối tượng
    protected void initComponents() {
        usernameLabel = new JLabel("Username : ");
        passwordLabel = new JLabel("Password : ");
        userText = new JTextField();
        userPassword = new JPasswordField();
        loginButton = new JButton("Login");
        backButton = new JButton("Back");
    }

    // Styling cho các components
    protected void styleComponents() {
        // Style cho Labels
        usernameLabel.setFont(FONT_LABEL);
        usernameLabel.setForeground(COLOR_LABEL);
        passwordLabel.setFont(FONT_LABEL);
        passwordLabel.setForeground(COLOR_LABEL);

        // Style cho TextFields
        styleTextField(userText);
        styleTextField(userPassword);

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

    // Hàm hỗ trợ style text field (để tái sử dụng ở lớp con)
    protected void styleTextField(JTextField field) {
        field.setFont(FONT_FIELD);
        field.setBackground(COLOR_FIELD_BG);
        field.setForeground(COLOR_LABEL);
        field.setCaretColor(COLOR_LABEL);
        field.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }

    // Căn chỉnh vị trí cho các components
    protected void layoutComponents() {
        // Vị trí Label và Textfield
        usernameLabel.setBounds(50, 50, 100, 30);
        passwordLabel.setBounds(50, 100, 100, 30);
        userText.setBounds(160, 50, 250, 30);
        userPassword.setBounds(160, 100, 250, 30);

        // Nút mặc định
        loginButton.setBounds(160, 160, 110, 40);
        backButton.setBounds(300, 160, 110, 40);

        add(usernameLabel);
        add(passwordLabel);
        add(userText);
        add(userPassword);
        add(loginButton);
        add(backButton);
    }

    // Cấu hình các thuộc tính của JFrame.
    protected void setupFrame() {
        super.setTitle("Login");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(COLOR_BACKGROUND);
    }

    // Getter / Setter giữ nguyên
    public String getUsername() { return userText.getText(); }
    public String getUserPassword() { return new String(userPassword.getPassword()); }
    public void setLoginButtonText(String text) { loginButton.setText(text); }
    public void addLoginListener(ActionListener actionListener) { loginButton.addActionListener(actionListener); }
    public void addBackListener(ActionListener actionListener) { backButton.addActionListener(actionListener); }
    public void showMessage(String message) { JOptionPane.showMessageDialog(this, message); }
}