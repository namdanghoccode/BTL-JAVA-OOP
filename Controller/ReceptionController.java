package Java_project.Controller;

import Java_project.Pattern.*;
import Java_project.View.*;
import Java_project.Model.RoomDAO;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ReceptionController {
    private ReceptionView receptionView;
    private LogoutView logoutView;

    // Room View
    private RoomView roomView;
    private AddRoomView addRoomView;
    private FindForUpdateView fIndForUpdateView;
    private UpdateRoomView updateRoomView;
    private DeleteRoomView deleteRoomView;

    private ButtonController navigationButtonController;

    // Room Controller
    private RoomController roomController;
    private AddRoomController addRoomController;
    private FindForUpdateController findForUpdateController;
    private UpdateRoomController updateRoomController;
    private DeleteRoomController deleteRoomController;

    private RoomDAO roomDAO;

    private ContentPanel mainContentPanel; // Nơi hiển thị các chức năng

    private final Map<String, Runnable> actionMap = new HashMap<>(); // Mapping tên hành động và các hành động



    public ReceptionController() {
        // Tạo ra giao diện trang Reception
        this.receptionView = new ReceptionView();

        // Tạo ra giao diện dialog Log Out
        this.logoutView = new LogoutView(this.receptionView.getFrame());

        // Tạo ra giao diện để thực hiện hành động trong Content panel
        this.mainContentPanel = this.receptionView.getContentPanel();

        initializeSubModules();
        defineActions();

        // Gắn các hành động
        NavigationPanel navPanel = this.receptionView.getNavigationPanel();
        this.navigationButtonController = new ButtonController(navPanel.getButtonMap(), this.actionMap);

        // Thực hiện các hành động
        this.navigationButtonController.attachListeners();

        // Cho trang Reception hiện ra
        this.receptionView.setVisible(true);
    }

    // Khởi tạo tất cả các View/Panel con và Controller tương ứng của chúng.
    private void initializeSubModules() {
        this.roomDAO = new RoomDAO();

        this.roomView = new RoomView();
        this.roomController = new RoomController(this.roomView, this.roomDAO);

        this.addRoomView = new AddRoomView();
        this.addRoomController = new AddRoomController(this.addRoomView, this.roomDAO, this.roomController);

        this.fIndForUpdateView = new FindForUpdateView();
        this.findForUpdateController = new FindForUpdateController(this.fIndForUpdateView, this.roomDAO, this);

        this.updateRoomView = new UpdateRoomView();
        this.updateRoomController = new UpdateRoomController(this.updateRoomView, this.roomDAO, this.roomController);

        this.deleteRoomView = new DeleteRoomView();
        this.deleteRoomController = new DeleteRoomController(this.deleteRoomView, this.roomDAO, this.roomController);
    }

    // Định nghĩa tất cả các hành động và đưa vào actionMap.
    private void defineActions() {
        actionMap.put("All Room Info", () -> {
            showPanelInContentArea(this.roomView);
            roomController.loadData();
        });
        actionMap.put("Add Room", () -> showPanelInContentArea(this.addRoomView));
        actionMap.put("Update Room", () -> showPanelInContentArea(this.fIndForUpdateView));
        actionMap.put("Delete Room", () -> showPanelInContentArea(this.deleteRoomView));
        actionMap.put("Logout", this::showLogoutDialog);
    }

    // Getter
    public UpdateRoomView getUpdateRoomView() {
            return this.updateRoomView;
    }

    // Hiển thị ra khung giao diện của các nút
    public void showPanelInContentArea(JPanel panel) {
        mainContentPanel.showPanel(panel);
    }

    // Hiển thị ra khung giao diện của nút Log out
    private void showLogoutDialog() {
        LogoutView logoutView = new LogoutView(this.receptionView.getFrame());
        new LogoutController(logoutView, this.receptionView);
        logoutView.setVisible(true);
    }
}
