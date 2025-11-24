package Java_project.View;

import Java_project.Pattern.*;
import javax.swing.*;
import java.awt.*;

public class ReceptionBaseView { // Không cần extends JFrame vì bạn đang dùng biến frame riêng bên trong
    protected JFrame frame;
    protected NavigationPanel navigationPanel;
    protected ContentPanel contentPanel;

    /**
     * Constructor tổng quát
     * @param title Tiêu đề của cửa sổ
     * @param buttonLabels Danh sách tên các nút
     * @param navColumns Số cột hiển thị trên thanh điều hướng
     */
    public ReceptionBaseView(String title, String[] buttonLabels, int navColumns) {
        // 1. Khởi tạo Frame
        frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 2. Thiết lập layout và nền cho content pane
        frame.getContentPane().setBackground(Color.WHITE);
        frame.setLayout(new BorderLayout(0, 5));

        // 3. Tạo các panel và thêm vào
        // Truyền mảng nút và số cột vào NavigationPanel
        navigationPanel = new NavigationPanel(buttonLabels, navColumns);
        contentPanel = new ContentPanel();

        frame.add(navigationPanel, BorderLayout.NORTH);
        frame.add(contentPanel, BorderLayout.CENTER);

        // 4. Frame setting
        frame.pack();
        frame.setLocationRelativeTo(null);
    }

    // --- Các hàm Getters & Helper chung ---

    public JFrame getFrame() {
        return this.frame;
    }

    public NavigationPanel getNavigationPanel() {
        return this.navigationPanel;
    }

    public ContentPanel getContentPanel() {
        return contentPanel;
    }

    public void setVisible(boolean visible){
        frame.setVisible(visible);
    }

    public void dispose() {
        frame.dispose();
    }
}
