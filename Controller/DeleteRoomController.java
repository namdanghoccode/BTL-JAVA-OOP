package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.DeleteRoomView;

import javax.swing.*;

public class DeleteRoomController {
    private final DeleteRoomView view;
    private final RoomDAO dao;
    private final RoomController roomController; // Needed to refresh the JTable

    public DeleteRoomController(DeleteRoomView view, RoomDAO dao, RoomController roomController) {
        this.view = view;
        this.dao = dao;
        this.roomController = roomController;

        // Attach event listeners upon initialization
        attachListeners();
    }

    /**
     * Attaches the listener for the "Delete" button.
     */
    private void attachListeners() {
        view.getDeleteButton().addActionListener(e -> processDelete());
    }

    /**
     * Handles the entire logic when the user clicks the "Delete" button.
     */
    private void processDelete() {
        // 1. Get the room number from the text field
        String roomNo = view.getRoomNoField().getText();

        // 2. Validate the input
        if (roomNo == null || roomNo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please enter the Room Number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. ASK FOR CONFIRMATION (The most important step for deletion)
        int choice = JOptionPane.showConfirmDialog(
                view, // Display the dialog over the current panel
                "Are you sure you want to delete room '" + roomNo + "'?\nThis action cannot be undone.",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        // 4. If the user does not select "YES", stop
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        // 5. Call the DAO to perform the deletion
        boolean success = dao.deleteRoom(roomNo.trim());

        // 6. Notify the user of the result
        if (success) {
            JOptionPane.showMessageDialog(view, "Room '" + roomNo + "' has been deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // Automatically refresh the JTable in the "All Room Info" panel
            if (roomController != null) {
                roomController.loadData();
            }

            // Clear the text from the search field
            view.resetForm();
        } else {
            JOptionPane.showMessageDialog(view, "Delete failed. Room '" + roomNo + "' not found or a database error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}