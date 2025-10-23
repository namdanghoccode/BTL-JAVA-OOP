package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.*;
import Java_project.Pattern.Room;

import javax.swing.*;

public class FindForUpdateController {
    private final FindForUpdateView view;
    private final RoomDAO dao;
    private final ReceptionController mainController; // <-- Needs the main Controller

    public FindForUpdateController(FindForUpdateView view, RoomDAO dao, ReceptionController mainController) {
        this.view = view;
        this.dao = dao;
        this.mainController = mainController;

        attachListeners();
    }

    private void attachListeners() {
        view.getFindButton().addActionListener(e -> findRoomToUpdate());
    }

    private void findRoomToUpdate() {
        // 1. Get the room number from the text field
        String roomNo = view.getRoomNoField().getText();

        // 2. Validate the input
        if (roomNo == null || roomNo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please enter the Room Number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Call the DAO to find the room
        Room room = dao.getRoomByNumber(roomNo.trim());

        // 4. Process the result
        if (room != null) {
            // 4a. ROOM FOUND

            // Get the UpdateRoomView from the main controller
            UpdateRoomView updateView = mainController.getUpdateRoomView();

            // Populate the 'updateView' form with data from the 'room' object
            // (You created this method in UpdateRoomView.java)
            updateView.setRoomData(
                    room.getId(),
                    room.getRoomNo(),
                    room.getRoomType(),
                    room.getPrice(),
                    room.getTotalBeds(),
                    room.getAvailableBeds()
            );

            // Ask the main controller to switch panels
            mainController.showPanelInContentArea(updateView);

            // Clear the text in the search form (for the next search)
            view.resetForm();

        } else {
            // 4b. ROOM NOT FOUND
            JOptionPane.showMessageDialog(view, "Room not found with number: " + roomNo, "Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }
}