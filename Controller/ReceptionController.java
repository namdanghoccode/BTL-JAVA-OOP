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
    private AddRoomView addRoomView;
    private UpdateRoomView updateRoomView;
    private ContentPanel mainContentPanel;

    private RoomController roomController;
    private AddRoomController addRoomController;

    private RoomDAO roomDAO;

    private final Map<String, Runnable> actionMap = new HashMap<>();
    private ButtonController navigationButtonController;

    public ReceptionController() {
        this.receptionView = new ReceptionView();
        this.logoutView = new LogoutView(this.receptionView.getFrame());

        this.mainContentPanel = this.receptionView.getContentPanel();

        initializeSubModules();
        defineActions();

        // Gắn các hành động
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
        this.roomDAO = new RoomDAO();

        this.roomView = new RoomView();
        this.roomController = new RoomController(this.roomView, this.roomDAO);

        this.addRoomView = new AddRoomView();
        this.addRoomController = new AddRoomController(this.addRoomView, this.roomDAO, this.roomController);

        this.updateRoomView = new UpdateRoomView();
    }

    // Định nghĩa TẤT CẢ các hành động và đưa vào actionMap.
    private void defineActions() {
        actionMap.put("All Room Info", () -> {
            showPanelInContentArea(this.roomView);
            roomController.loadData();
        });

        actionMap.put("Add Room", () -> showPanelInContentArea(this.addRoomView));
        actionMap.put("Update Room", () -> showPanelInContentArea(this.updateRoomView));
        actionMap.put("Logout", this::showLogoutDialog);
    }

    // Xóa nội dung cũ trong ContentPanel và hiển thị một panel mới.
    private void showPanelInContentArea(JPanel panel) {
        mainContentPanel.showPanel(panel);
    }

    private void showLogoutDialog() {
        LogoutView logoutView = new LogoutView(this.receptionView.getFrame());
        new LogoutController(logoutView, this.receptionView);
        logoutView.setVisible(true);
    }
}
