package Java_project.Modules;

import Java_project.Controller.*;
import Java_project.Model.RoomDAO;
import Java_project.View.*;
import java.util.Map;

// SỬA: Thêm Generic <ReceptionAdminController>
public class RoomModule implements IModule<ReceptionAdminController> {
    private final ReceptionAdminController mainController;
    private final RoomDAO roomDao;

    // Public Getters
    private RoomController roomController;
    private UpdateRoomView updateRoomView;

    // Internal Views
    private RoomView roomView;
    private AddRoomView addRoomView;
    private FindForUpdateView findRoomView;
    private DeleteRoomView deleteRoomView;

    public RoomModule(ReceptionAdminController mainController, RoomDAO roomDao) {
        this.mainController = mainController;
        this.roomDao = roomDao;
    }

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

    @Override
    public void registerActions(Map<String, Runnable> actionMap, ReceptionAdminController mainController) {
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