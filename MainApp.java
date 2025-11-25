package Java_project;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

// Import các thành phần cần thiết
import Java_project.Controller.LoginPatientController;
import Java_project.Controller.RegisterPatientController;
import Java_project.Model.PatientUserDAO;
import Java_project.View.LoginAdminView;
import Java_project.View.LoginPatientView;
import Java_project.Controller.LoginAdminController;
import Java_project.Model.UserDAO;
import Java_project.View.RegisterPatientView;

// Import thêm các class mới của Doctor
import Java_project.Controller.LoginDoctorController;
import Java_project.View.LoginDoctorView;
import Java_project.Model.DoctorUserDAO;

public class MainApp extends JFrame {

    private final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private final Color BACKGROUND_COLOR = new Color(236, 240, 241);

    public MainApp() {
        setTitle("Hệ Thống Quản Lý Bệnh Viện");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND_COLOR);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(400, 80));

        JLabel lblTitle = new JLabel("CHỌN VAI TRÒ", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // Panel chứa nút
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(new EmptyBorder(40, 50, 40, 50));

        JButton btnAdmin = createStyledButton("ADMINISTRATOR");
        JButton btnDoctor = createStyledButton("DOCTOR");
        JButton btnPatient = createStyledButton("PATIENT");

        // 1. Sự kiện cho Admin
        btnAdmin.addActionListener(e -> {
            this.dispose();
            try {
                LoginAdminView view = new LoginAdminView();
                UserDAO dao = new UserDAO();
                new LoginAdminController(view, dao);
                view.setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // 2. Sự kiện cho Doctor (ĐÃ CẬP NHẬT)
        btnDoctor.addActionListener(e -> {
            this.dispose(); // Đóng cửa sổ chọn vai trò
            try {
                LoginDoctorView view = new LoginDoctorView();
                DoctorUserDAO dao = new DoctorUserDAO();
                new LoginDoctorController(view, dao);
                view.setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Lỗi khi mở giao diện Doctor: " + ex.getMessage());
            }
        });

        // 3. Sự kiện cho Patient
        btnPatient.addActionListener(e -> {
            Object[] options = {"Chưa", "Rồi"};
            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Bạn đã có tài khoản chưa?",
                    "Xác nhận tài khoản",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[1]
            );

            if (choice == 1) {
                this.dispose();
                try {
                    LoginPatientView view = new LoginPatientView();
                    PatientUserDAO pudao = new PatientUserDAO();
                    new LoginPatientController(view, pudao);
                    view.setVisible(true);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

            } else if (choice == 0) {
                this.dispose();
                try {
                    RegisterPatientView registerView = new RegisterPatientView();
                    PatientUserDAO dao = new PatientUserDAO();
                    new RegisterPatientController(registerView, dao);
                    registerView.setVisible(true);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        buttonPanel.add(btnAdmin);
        buttonPanel.add(btnDoctor);
        buttonPanel.add(btnPatient);

        add(buttonPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel("© 2023 Hospital System", SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(10, 0, 10, 0));
        footer.setForeground(Color.GRAY);
        add(footer, BorderLayout.SOUTH);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(Color.WHITE);
        btn.setForeground(PRIMARY_COLOR);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 2));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}