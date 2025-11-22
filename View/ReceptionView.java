package hospital_management.View;

import hospital_management.Pattern.*;
import javax.swing.*;
import java.awt.*;

public class ReceptionView extends JFrame {
    private JFrame frame;
    private NavigationPanel navigationPanel;
    private ContentPanel contentPanel; // Giữ lại ContentPanel

    public ReceptionView() {
        // 1. Khởi tạo Frame
        // Đã chọn tiêu đề "Hospital Management System" hoặc "Reception"
        frame = new JFrame("Hospital Management System - Reception"); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(1000, 700)); 

        // 2. Thiết lập layout và nền cho content pane
        frame.getContentPane().setBackground(Color.WHITE);
        frame.setLayout(new BorderLayout(0, 5));

        // 3. Tạo các panel và thêm vào
        navigationPanel = new NavigationPanel();
        contentPanel = new ContentPanel();

        frame.add(navigationPanel, BorderLayout.NORTH);
        frame.add(contentPanel, BorderLayout.CENTER);

        // 4. Frame setting
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    // --- Getters ---

    public JFrame getFrame() {
        return this.frame;
    }

    public NavigationPanel getNavigationPanel() {
        return this.navigationPanel;
    }

    // Bắt buộc để Controller truy cập và gọi ContentPanel.showPanel()
    public ContentPanel getContentPanel() {
        return this.contentPanel;
    }

    // Hàm hiện reception
    public void setVisible(boolean visible){
        frame.setVisible(visible);
    }

    // Hàm ẩn reception
    public void dispose() {
        frame.dispose();
    }
}