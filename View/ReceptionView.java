package Java_project.View;

import Java_project.Pattern.*;
import javax.swing.*;
import java.awt.*;

public class ReceptionView extends JFrame {
    private JFrame frame;
    private NavigationPanel navigationPanel;
    private ContentPanel contentPanel;

    public ReceptionView() {

        // 1. Khởi tạo Frame
        frame = new JFrame("Reception");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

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

    // Getters
    public JFrame getFrame() {
        return this.frame;
    }

    public NavigationPanel getNavigationPanel() {
        return this.navigationPanel;
    }

    public ContentPanel getContentPanel() {
        return contentPanel;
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
