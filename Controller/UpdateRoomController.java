package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.UpdateRoomView; // Assuming you have this file
import javax.swing.*;

public class UpdateRoomController {

    private final UpdateRoomView view;
    private final RoomDAO dao;
    private final RoomController roomController; // To refresh the main JTable

    /**
     * Constructor for UpdateRoomController.
     *
     * @param view           The update view (UpdateRoomView)
     * @param dao            The DAO (RoomDAO)
     * @param roomController The main controller (to call loadData() after update)
     */
    public UpdateRoomController(UpdateRoomView view, RoomDAO dao, RoomController roomController) {
        this.view = view;
        this.dao = dao;
        this.roomController = roomController;

        // Attach listeners
        attachListeners();
    }

    private void attachListeners() {
        // "Update" button (variable name saveButton in UpdateRoomView)
        view.getSaveButton().addActionListener(e -> saveUpdatedRoom());

        // "Cancel" button
        view.getCancelButton().addActionListener(e -> resetForm());
    }

    /**
     * Gets data from the form, validates it, and calls DAO to update the database.
     */
    private void saveUpdatedRoom() {
        try {
            // --- 1. Get data from View ---
            String roomNO = view.getRoomNoField().getText();
            String roomType = (String) view.getRoomTypeCombo().getSelectedItem();
            int price = (Integer) view.getPriceSpinner().getValue();
            int totalBeds = (Integer) view.getTotalBedsSpinner().getValue();
            int availableBeds = (Integer) view.getAvailableBedsSpinner().getValue();

            // --- 2. Validate data ---
            if (roomNO == null || roomNO.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Error: Room Number not found. Cannot update.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (price <= 0) {
                JOptionPane.showMessageDialog(view, "Room price must be a positive number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (availableBeds > totalBeds) {
                JOptionPane.showMessageDialog(view, "Available beds cannot be greater than total beds.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // --- 3. Call DAO to update ---
            // Note: We are not updating the RoomNo
            boolean success = dao.updateRoom(roomNO, roomType, price, totalBeds, availableBeds);

            // --- 4. Respond to user ---
            if (success) {
                JOptionPane.showMessageDialog(view, "Room updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Automatically refresh the JTable in RoomView
                roomController.loadData();
            } else {
                JOptionPane.showMessageDialog(view, "Update failed. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Error: Invalid data format. Cannot update.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Resets the form to its initial state.
     * (This can be customized, e.g., switch back to the RoomView panel)
     */
    private void resetForm() {
        // Reset values as in the UpdateRoomView constructor
        view.getIdField().setText("(Select room to edit)");
        view.getRoomNoField().setText("");
        view.getRoomTypeCombo().setSelectedIndex(0);
        view.getPriceSpinner().setValue(10000);
        view.getTotalBedsSpinner().setValue(1);
        view.getAvailableBedsSpinner().setValue(1);
    }
}