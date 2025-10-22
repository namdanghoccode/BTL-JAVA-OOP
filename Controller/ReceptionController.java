package Java_project.Controller;

import Java_project.Pattern.*;
import Java_project.View.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class ReceptionController {
    private ReceptionView receptionView;
    private LogoutView logoutView;
    private ContentPanel mainContentPanel;

    private final Map<String, Runnable> actionMap = new HashMap<>();

    private ButtonController buttonController;

    public ReceptionController() {
        this.receptionView = new ReceptionView();
        this.logoutView = new LogoutView(this.receptionView.getFrame());
        initListeners();
        this.receptionView.setVisible(true);
    }

    // Khởi tạo tất cả các View/Panel con và Controller tương ứng của chúng.
    private void initializeSubModules() {

    }

    // Định nghĩa TẤT CẢ các hành động và đưa vào actionMap.
    private void defineActions() {

    }

    // Xóa nội dung cũ trong ContentPanel và hiển thị một panel mới.
    private void showPanelInContentArea(JPanel panel) {
        mainContentPanel.removeAll();
        mainContentPanel.add(panel, BorderLayout.CENTER);
        mainContentPanel.revalidate();
        mainContentPanel.repaint();
    }

    private void initListeners() {
        JButton mainLogoutButton = this.receptionView.getNavigationPanel().getLogoutButton();
        mainLogoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showLogoutDialog();
            }
        });
    }

    private void showLogoutDialog() {
        LogoutView logoutView = new LogoutView(this.receptionView.getFrame());
        new LogoutController(logoutView, this.receptionView);
        logoutView.setVisible(true);
    }
}
