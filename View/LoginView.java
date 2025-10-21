package Java_project.View;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.Color; // Import thư viện màu
import java.awt.Font; // Import thư viện font

public class LoginView extends JFrame {
    private JTextField userText;
    private JPasswordField userPassword;
    private JButton loginButton;

    //1. Định nghĩa bảng màu
    private final Color COLOR_BACKGROUND = new Color(0x2C3E50); // Xanh đen
    private final Color COLOR_LABEL = new Color(0xECF0F1);      // Trắng
    private final Color COLOR_FIELD_BG = new Color(0x34495E);   // Xanh xám
    private final Color COLOR_BUTTON = new Color(0x3498DB);      // Xanh dương
    private final Color COLOR_BUTTON_TEXT = Color.WHITE;

    public LoginView() {
        super("Login");

        //2. Định nghĩa Font chữ
        Font fontLabel = new Font("Arial", Font.BOLD, 14);
        Font fontField = new Font("Arial", Font.PLAIN, 14);

        //Tạo các components
        JLabel usernameLabel = new JLabel("Username : ");
        JLabel passwordLabel = new JLabel("Password : ");

        //3. Style cho Labels
        usernameLabel.setFont(fontLabel);
        usernameLabel.setForeground(COLOR_LABEL);
        passwordLabel.setFont(fontLabel);
        passwordLabel.setForeground(COLOR_LABEL);

        // Căn chỉnh lại vị trí
        usernameLabel.setBounds(50, 70, 100, 30);
        passwordLabel.setBounds(50, 120, 100, 30);

        userText = new JTextField();
        userPassword = new JPasswordField();

        //4. Style cho TextFields
        userText.setFont(fontField);
        userText.setBackground(COLOR_FIELD_BG);
        userText.setForeground(COLOR_LABEL); // Màu chữ khi gõ
        userText.setCaretColor(COLOR_LABEL); // Màu con trỏ nhấp nháy
        userText.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); // Thêm padding

        userPassword.setFont(fontField);
        userPassword.setBackground(COLOR_FIELD_BG);
        userPassword.setForeground(COLOR_LABEL);
        userPassword.setCaretColor(COLOR_LABEL);
        userPassword.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); // Thêm padding

        // Căn chỉnh lại vị trí
        userText.setBounds(160, 70, 250, 30);
        userPassword.setBounds(160, 120, 250, 30);

        loginButton = new JButton("Login");

        // 5. Style cho Button
        loginButton.setFont(fontLabel); // Dùng font đậm
        loginButton.setBackground(COLOR_BUTTON);
        loginButton.setForeground(COLOR_BUTTON_TEXT);
        loginButton.setOpaque(true); // Cần thiết để màu nền hiển thị
        loginButton.setBorderPainted(false); // Tắt viền 3D mặc định

        // Căn chỉnh lại (cho nút to ra và vào giữa)
        loginButton.setBounds(175, 190, 150, 40);

        // Thêm components vào frame
        add(usernameLabel);
        add(passwordLabel);
        add(userText);
        add(userPassword);
        add(loginButton);

        // Cấu hình frame
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // 6. Đặt màu nền chính cho Frame
        getContentPane().setBackground(COLOR_BACKGROUND);
    }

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