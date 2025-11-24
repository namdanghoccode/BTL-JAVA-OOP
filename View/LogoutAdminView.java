package Java_project.View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LogoutAdminView extends JDialog {

    // 1. Components
    private JLabel label;
    private JButton quitButton, backButton;
    private JPanel buttonPanel; // Panel để chứa các nút

    // 2. Bảng màu (Constants)
    private final Color COLOR_BACKGROUND = new Color(0x2C3E50);
    private final Color COLOR_TEXT = new Color(0xECF0F1);
    private final Color COLOR_BTN_QUIT = new Color(0xE74C3C);
    private final Color COLOR_BTN_BACK = new Color(0x3498DB);
    private final Color COLOR_BTN_TEXT = Color.WHITE;

    // 3. Font chữ (Constants)
    private final Font FONT_LABEL = new Font("Arial", Font.BOLD, 18);
    private final Font FONT_BUTTON = new Font("Arial", Font.BOLD, 14);

    public LogoutAdminView(JFrame parent) {
        // 'true' (modal) nghĩa là người dùng phải bấm nút trước khi quay lại
        super(parent, "Log Out", true);

        initComponents();
        styleComponents();
        layoutComponents();
        setupDialog(parent); // 'parent' được dùng để căn giữa
    }

    // khởi tạo các đối tượng
    private void initComponents() {
        label = new JLabel("Are you sure you want to log out?");
        quitButton = new JButton("Log Out");
        backButton = new JButton("Cancel");
        buttonPanel = new JPanel();
    }

    // All Components styling
    private void styleComponents() {
        // Label
        label.setFont(FONT_LABEL);
        label.setForeground(COLOR_TEXT);
        label.setHorizontalAlignment(SwingConstants.CENTER); // Căn giữa chữ
        // Thêm padding (viền trống) xung quanh label
        label.setBorder(BorderFactory.createEmptyBorder(30, 40, 10, 40));

        // Panel cho các nút
        buttonPanel.setBackground(COLOR_BACKGROUND); // Nền panel giống nền chính

        // Nút (sử dụng hàm trợ giúp)
        styleButton(quitButton, COLOR_BTN_QUIT);
        styleButton(backButton, COLOR_BTN_BACK);
    }

    // Button styling
    private void styleButton(JButton button, Color background) {
        button.setFont(FONT_BUTTON);
        button.setBackground(background);
        button.setForeground(COLOR_BTN_TEXT);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false); // Bỏ viền khi click
        button.setPreferredSize(new Dimension(120, 40));
    }

    // Layout
    private void layoutComponents() {
        // Layout chính (10px gap)
        setLayout(new BorderLayout(10, 10));

        // Thêm Label (Phần giữa)
        add(label, BorderLayout.CENTER);

        // Thiết lập layout cho panel nút
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10)); // Căn giữa nút
        buttonPanel.add(quitButton);
        buttonPanel.add(backButton);

        // Thêm panel nút (Phần dưới)
        add(buttonPanel, BorderLayout.SOUTH);
    }

    // Cấu hình các thuộc tính của JDialog.
    private void setupDialog(Frame parent) {
        getContentPane().setBackground(COLOR_BACKGROUND);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE); // Tắt dialog khi ấn 'X'
        setSize(450, 250);
        setLocationRelativeTo(parent); // Căn giữa so với cửa sổ cha
    }

    // Getters
    public JButton getQuitButton() {
        return quitButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    // Các hàm add listener
    public void addQuitListener(ActionListener listener) {
        quitButton.addActionListener(listener);
    }

    public void addBackListener(ActionListener listener) {
        backButton.addActionListener(listener);
    }
}