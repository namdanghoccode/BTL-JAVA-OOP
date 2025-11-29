package Java_project.Modules;

import Java_project.Controller.*;
import Java_project.Model.RoomDAO;
import Java_project.View.*;
import java.util.Map;

public class RoomModule implements IModule<MainAdminController> {
    // Controller điều phối giao diện Admin
    private final MainAdminController mainController;
    // Đối tượng xử lý dữ liệu phòng bệnh
    private final RoomDAO roomDao;

    // Các Controller và View quản lý phòng
    private RoomController roomController;
    private UpdateRoomView updateRoomView;

    private RoomView roomView;
    private AddRoomView addRoomView;
    private FindForUpdateView findRoomView;
    private DeleteRoomView deleteRoomView;

    public RoomModule(MainAdminController mainController, RoomDAO roomDao) {
        this.mainController = mainController;
        this.roomDao = roomDao;
    }

    // Khởi tạo tất cả các View và Controller chức năng (Thêm, Sửa, Xóa, Xem)
    @Override
    public void initialize() {
        this.roomView = new RoomView();
        this.roomController = new RoomController(roomView, roomDao);

        this.addRoomView = new AddRoomView();
        new AddRoomController(addRoomView, roomDao, roomController);

        this.updateRoomView = new UpdateRoomView();
        new UpdateRoomController(updateRoomView, roomDao, roomController);

        this.findRoomView = new FindForUpdateView();
        new FindForUpdateRoomController(findRoomView, roomDao, mainController);

        this.deleteRoomView = new DeleteRoomView();
        new DeleteRoomController(deleteRoomView, roomDao, roomController);
    }

    // Gán hành động chuyển màn hình cho các nút quản lý phòng
    @Override
    public void registerActions(Map<String, Runnable> actionMap, MainAdminController mainController) {
        actionMap.put("All Room Info", () -> {
            roomController.loadData();
            mainController.showPanelInContentArea(roomView);
        });

        actionMap.put("Add Room", () -> mainController.showPanelInContentArea(addRoomView));

        actionMap.put("Update Room", () -> mainController.showPanelInContentArea(findRoomView));

        actionMap.put("Delete Room", () -> mainController.showPanelInContentArea(deleteRoomView));
    }

    public RoomController getController() { return roomController; }
    public UpdateRoomView getUpdateView() { return updateRoomView; }
}