package Java_project.Controller;

import Java_project.Pattern.*;
import Java_project.View.*;
import Java_project.Model.RoomDAO;
import Java_project.Model.DepartmentDAO;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ReceptionController {
    private ReceptionView receptionView;
    private LogoutView logoutView;

    // --- Room Components ---
    private RoomView roomView;
    private AddRoomView addRoomView;
    private FindForUpdateView fIndForUpdateView;
    private UpdateRoomView updateRoomView;
    private DeleteRoomView deleteRoomView;

    // --- Department Components (BỔ SUNG) ---
    private DepartmentView departmentView;
    private AddDepartmentView addDepartmentView;
    private FindForUpdateDepartmentView findForUpdateDepartmentView;
    private UpdateDepartmentView updateDepartmentView;
    private DeleteDepartmentView deleteDepartmentView; // 1. VIEW: Xóa Department

    private ButtonController navigationButtonController;
    private RoomController roomController;
    private AddRoomController addRoomController;
    private FindForUpdateController findForUpdateController;
    private UpdateRoomController updateRoomController;
    private DeleteRoomController deleteRoomController;

    // --- Department Controller (BỔ SUNG) ---
    private DepartmentController departmentController;
    private AddDepartmentController addDepartmentController;
    private FindForUpdateDepartmentController findForUpdateDepartmentController;
    private UpdateDepartmentController updateDepartmentController;
    private DeleteDepartmentController deleteDepartmentController; // 2. CONTROLLER: Xóa Department

    // --- DAOs ---
    private RoomDAO roomDAO;
    private DepartmentDAO departmentDAO;

    private ContentPanel mainContentPanel;
    private final Map<String, Runnable> actionMap = new HashMap<>();


    public ReceptionController() {
        this.receptionView = new ReceptionView();
        this.logoutView = new LogoutView(this.receptionView.getFrame());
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
        // Khởi tạo DAOs
        this.roomDAO = new RoomDAO();
        this.departmentDAO = new DepartmentDAO();

        // --- Room Modules ---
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

        // --- Department Modules ---
        this.departmentView = new DepartmentView();
        this.departmentController = new DepartmentController(this.departmentView, this.departmentDAO);

        this.addDepartmentView = new AddDepartmentView();
        this.addDepartmentController = new AddDepartmentController(
                this.addDepartmentView,
                this.departmentDAO,
                this.departmentController
        );

        this.findForUpdateDepartmentView = new FindForUpdateDepartmentView();
        this.updateDepartmentView = new UpdateDepartmentView();
        this.findForUpdateDepartmentController = new FindForUpdateDepartmentController(
                this.findForUpdateDepartmentView,
                this.departmentDAO,
                this
        );
        this.updateDepartmentController = new UpdateDepartmentController(
                this.updateDepartmentView,
                this.departmentDAO,
                this.departmentController
        );

        // 3. KHỞI TẠO DELETE DEPARTMENT
        this.deleteDepartmentView = new DeleteDepartmentView();
        this.deleteDepartmentController = new DeleteDepartmentController(
                this.deleteDepartmentView,
                this.departmentDAO,
                this.departmentController // Truyền Controller để refresh bảng sau khi xóa
        );
    }


    // Định nghĩa tất cả các hành động và đưa vào actionMap.
    private void defineActions() {
        // --- Room Actions ---
        actionMap.put("All Room Info", () -> {
            showPanelInContentArea(this.roomView);
            roomController.loadData();
        });

        actionMap.put("Add Room", () -> showPanelInContentArea(this.addRoomView));
        actionMap.put("Update Room", () -> showPanelInContentArea(this.fIndForUpdateView));
        actionMap.put("Delete Room", () -> showPanelInContentArea(this.deleteRoomView));

        // --- Department Actions (BỔ SUNG) ---
        actionMap.put("All Department Info", () -> {
            showPanelInContentArea(this.departmentView);
            departmentController.loadData();
        });

        actionMap.put("Add Department", () -> showPanelInContentArea(this.addDepartmentView));

        actionMap.put("Update Department", () -> showPanelInContentArea(this.findForUpdateDepartmentView));

        // 4. ĐỊNH NGHĨA ACTION CHO DELETE DEPARTMENT
        actionMap.put("Delete Department", () -> showPanelInContentArea(this.deleteDepartmentView));

        actionMap.put("Logout", this::showLogoutDialog);
    }

    // Getter (Giữ nguyên)
    public UpdateRoomView getUpdateRoomView() {
        return this.updateRoomView;
    }

    // Getter cho Update Department (Giữ nguyên)
    public UpdateDepartmentView getUpdateDepartmentView() {
        return this.updateDepartmentView;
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