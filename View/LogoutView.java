package Java_project.View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

// 1. Dùng JDialog (hộp thoại) thay vì JFrame (cửa sổ chính)
public class LogoutView extends JDialog {

    private JLabel label;
    private JButton quitButton, backButton;

    // --- Bảng màu (giống LoginView) ---
    private final Color COLOR_BACKGROUND = new Color(0x2C3E50);
    private final Color COLOR_TEXT = new Color(0xECF0F1);
    private final Color COLOR_BTN_QUIT = new Color(0xE74C3C);
    private final Color COLOR_BTN_BACK = new Color(0x3498DB);
    private final Color COLOR_BTN_TEXT = Color.WHITE;
    private final Font FONT_LABEL = new Font("Arial", Font.BOLD, 18);
    private final Font FONT_BUTTON = new Font("Arial", Font.BOLD, 14);

    public LogoutView(JFrame parent) { // Nhận cửa sổ cha để khóa
        // super(parent, title, isModal)
        // 'true' (modal) nghĩa là người dùng phải bấm nút trước khi quay lại
        super(parent, "Log Out", true);

        // 2. Dùng Layout Manager
        setLayout(new BorderLayout(10, 10)); // Layout chính (10px gap)
        getContentPane().setBackground(COLOR_BACKGROUND);

        // Label (Phần giữa)
        label = new JLabel("Are you sure you want to log out?"); // Sửa ngữ pháp
        label.setFont(FONT_LABEL);
        label.setForeground(COLOR_TEXT);
        label.setHorizontalAlignment(SwingConstants.CENTER); // Căn giữa chữ
        // Thêm padding (viền trống) xung quanh label
        label.setBorder(BorderFactory.createEmptyBorder(30, 40, 10, 40));
        add(label, BorderLayout.CENTER);

        // --- Panel cho các nút (Phần dưới) ---
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10)); // Căn giữa nút
        buttonPanel.setBackground(COLOR_BACKGROUND); // Nền panel trong suốt

        // Nút Quit/Logout
        quitButton = new JButton("Log Out");
        styleButton(quitButton, COLOR_BTN_QUIT);

        // Nút Back/Cancel
        backButton = new JButton("Cancel");
        styleButton(backButton, COLOR_BTN_BACK);

        buttonPanel.add(quitButton);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Cài đặt Dialog
        // 3. Sửa lỗi nghiêm trọng: Dùng DISPOSE_ON_CLOSE
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(450, 250);
        setLocationRelativeTo(parent);
    }

    // Phương thức trợ giúp để style nút cho đẹp
    private void styleButton(JButton button, Color background) {
        button.setFont(FONT_BUTTON);
        button.setBackground(background);
        button.setForeground(COLOR_BTN_TEXT);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false); // Bỏ viền khi click
        button.setPreferredSize(new Dimension(120, 40));
    }

    public JButton getQuitButton() {
        return quitButton;
    }

    public JButton getBackButton() {
        return backButton;
    }
}