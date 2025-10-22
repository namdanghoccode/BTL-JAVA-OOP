package Java_project.Controller;

import Java_project.Pattern.*;
import Java_project.View.*;
import Java_project.Model.RoomDAO;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ReceptionController {
    private ReceptionView receptionView;
    private LogoutView logoutView;
    private RoomView roomView;
    private ContentPanel mainContentPanel;

    private RoomController roomController; // <-- LỖI 3: Thêm biến này

    private final Map<String, Runnable> actionMap = new HashMap<>();
    private ButtonController navigationButtonController;

    public ReceptionController() {
        this.receptionView = new ReceptionView();
        this.logoutView = new LogoutView(this.receptionView.getFrame());

        // --- SỬA LỖI 2: Khởi tạo mainContentPanel ---
        this.mainContentPanel = this.receptionView.getContentPanel();
        // Ghi đè layout (ContentPanel của bạn đang là null layout)
        this.mainContentPanel.setLayout(new BorderLayout());
        // ------------------------------------------

        initializeSubModules();
        defineActions();

        // Gắn các hành động (code này OK)
        NavigationPanel navPanel = this.receptionView.getNavigationPanel();
        this.navigationButtonController = new ButtonController(
                navPanel.getButtonMap(),
                this.actionMap
        );
        this.navigationButtonController.attachListeners();

        this.receptionView.setVisible(true);
    }

    // Khởi tạo tất cả các View/Panel con và Controller tương ứng của chúng.
    private void initializeSubModules() {
        this.roomView = new RoomView();

        // --- SỬA LỖI 3: Khởi tạo RoomController ---
        // (Giả sử bạn đã tạo file RoomController.java và RoomDAO.java)
        this.roomController = new RoomController(this.roomView, new RoomDAO());
    }

    // Định nghĩa TẤT CẢ các hành động và đưa vào actionMap.
    private void defineActions() {

        // --- SỬA LỖI 1 (Key) & LỖI 3 (Logic) ---
        actionMap.put("All Room Info", () -> { // Key phải khớp "All Room Info"
            // Bước 1: Hiển thị panel
            showPanelInContentArea(this.roomView);
            // Bước 2: Tải dữ liệu
            roomController.loadData();
        });

        actionMap.put("Logout", this::showLogoutDialog);
    }

    // Xóa nội dung cũ trong ContentPanel và hiển thị một panel mới.
    private void showPanelInContentArea(JPanel panel) {
        // (Phương thức này giờ sẽ chạy đúng vì mainContentPanel không còn null)
        mainContentPanel.removeAll();
        mainContentPanel.add(panel, BorderLayout.CENTER);
        mainContentPanel.revalidate();
        mainContentPanel.repaint();
    }

    private void showLogoutDialog() {
        LogoutView logoutView = new LogoutView(this.receptionView.getFrame());
        new LogoutController(logoutView, this.receptionView);
        logoutView.setVisible(true);
    }
}
