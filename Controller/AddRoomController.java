package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.AddRoomView;
import javax.swing.*;

public class AddRoomController {
    private final AddRoomView view;
    private final RoomDAO dao;
    private final RoomController roomController; // To refresh the table after adding

    public AddRoomController(AddRoomView view, RoomDAO dao, RoomController roomController) {
        this.view = view;
        this.dao = dao;
        this.roomController = roomController;

        // Attach event listeners
        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveRoom());
        view.getCancelButton().addActionListener(e -> clearForm());
    }

    private void saveRoom() {
        try {
            // --- 1. Get data from View (including RoomNo) ---
            String roomNo = view.getRoomNoField().getText(); // <-- Get new data
            String roomType = (String) view.getRoomTypeCombo().getSelectedItem();
            int price = (Integer) view.getPriceSpinner().getValue();
            int totalBeds = (Integer) view.getTotalBedsSpinner().getValue();
            int availableBeds = (Integer) view.getAvailableBedsSpinner().getValue();
            String status = (String) view.getStatusCombo().getSelectedItem();

            // --- 2. Validate data ---
            if (roomNo == null || roomNo.trim().isEmpty()) { // <-- Check RoomNo
                JOptionPane.showMessageDialog(view, "Please enter the Room Number.", "Error", JOptionPane.ERROR_MESSAGE);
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

            // --- 3. Call DAO to add to database ---
            boolean success = dao.addRoom(roomNo, roomType, price, totalBeds, availableBeds, status);

            // --- 4. Respond to user ---
            if (success) {
                JOptionPane.showMessageDialog(view, "New room added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); // Clear the form

                // Automatically refresh the JTable in RoomView
                roomController.loadData();
            } else {
                JOptionPane.showMessageDialog(view, "Failed to add room. (Room Number may already exist)", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Resets all fields in the form to their default values.
     */
    private void clearForm() {
        view.getRoomNoField().setText(""); // <-- Clear RoomNo
        view.getRoomTypeCombo().setSelectedIndex(0);
        view.getPriceSpinner().setValue(10000);
        view.getTotalBedsSpinner().setValue(1);
        view.getAvailableBedsSpinner().setValue(1);
        view.getStatusCombo().setSelectedIndex(0);
    }
}