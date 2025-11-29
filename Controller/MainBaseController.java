package Java_project.Controller;

import Java_project.View.ReceptionBaseView;
import Java_project.View.LogoutView;
import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public abstract class MainBaseController {
    // View cơ sở chung cho các màn hình Reception
    protected ReceptionBaseView view;
    // Bản đồ lưu trữ các hành động (Action) của các nút menu
    protected Map<String, Runnable> actionMap;

    public MainBaseController(ReceptionBaseView view) {
        this.view = view;
        this.actionMap = new HashMap<>();
    }

    // Khởi tạo controller và gán sự kiện cho các nút
    protected void initController() {
        actionMap.put("Logout", this::handleLogout);
        new ButtonController(view.getNavigationPanel().getButtonMap(), actionMap).attachListeners();
        view.setVisible(true);
    }

    // Xử lý hiển thị dialog đăng xuất
    protected void handleLogout() {
        LogoutView dialog = new LogoutView(view.getFrame());
        new LogoutController(dialog, view.getFrame(), getOnLogoutAction());
        dialog.setVisible(true);
    }

    // Phương thức trừu tượng: Định nghĩa hành động cụ thể sau khi logout thành công
    protected abstract Runnable getOnLogoutAction();

    // Hiển thị một panel mới vào khu vực nội dung chính
    public void showPanelInContentArea(JPanel newPanel) {
        this.view.getContentPanel().showPanel(newPanel);
    }
}