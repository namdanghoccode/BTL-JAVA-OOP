package Java_project;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

// Import các thành phần cần thiết để mở màn hình Login
import Java_project.View.LoginAdminView;
import Java_project.Controller.LoginAdminController;
import Java_project.Model.UserDAO;

public class MainApp extends JFrame {

    // Định nghĩa màu sắc chủ đạo
    private final Color PRIMARY_COLOR = new Color(52, 152, 219); // Xanh dương
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241); // Xám rất nhạt

    public MainApp() {
        // 1. Cài đặt JFrame
        setTitle("Hệ Thống Quản Lý Bệnh Viện");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND_COLOR);

        // 2. Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(400, 80));
        headerPanel.setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("CHỌN VAI TRÒ", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);

        // 3. Panel chứa các nút
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 1, 20, 20));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(new EmptyBorder(40, 50, 40, 50));

        // 4. Tạo nút
        JButton btnAdmin = createStyledButton("ADMINISTRATOR");
        JButton btnDoctor = createStyledButton("DOCTOR");
        JButton btnPatient = createStyledButton("PATIENT");

        // --- PHẦN QUAN TRỌNG ĐÃ SỬA ĐỔI ---
        // 5. Thêm hành động cho nút Admin
        btnAdmin.addActionListener(e -> {
            // B1: Đóng cửa sổ chọn vai trò hiện tại
            this.dispose();

            // B2: Khởi tạo màn hình Login theo mô hình MVC
            try {
                LoginAdminView view = new LoginAdminView();
                UserDAO dao = new UserDAO(); // Đảm bảo bạn đã có class UserDAO trong package Model
                new LoginAdminController(view, dao);

                // B3: Hiển thị màn hình Login
                view.setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi khi mở màn hình đăng nhập: " + ex.getMessage());
            }
        });
        // ----------------------------------

        btnDoctor.addActionListener(e -> JOptionPane.showMessageDialog(this, "Đăng nhập: Doctor (Chưa phát triển)"));
        btnPatient.addActionListener(e -> JOptionPane.showMessageDialog(this, "Đăng nhập: Patient (Chưa phát triển)"));

        buttonPanel.add(btnAdmin);
        buttonPanel.add(btnDoctor);
        buttonPanel.add(btnPatient);

        add(buttonPanel, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("© 2023 Hospital System", SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(10, 0, 10, 0));
        footer.setForeground(Color.GRAY);
        add(footer, BorderLayout.SOUTH);
    }

    // === Hàm tạo nút tĩnh ===
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);

        // Style tĩnh cơ bản
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(Color.WHITE);
        btn.setForeground(PRIMARY_COLOR);
        btn.setFocusPainted(false);

        btn.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 2));

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainApp().setVisible(true);
        });
    }
}