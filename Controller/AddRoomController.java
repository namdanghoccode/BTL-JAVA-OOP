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

    /**
     * SỬA LỖI: Đọc ID từ form và truyền vào DAO
     */
    private void saveRoom() {
        try {
            // --- 1. Get data from View ---

            // SỬA: Lấy ID từ idField
            String idString = view.getIdField().getText();
            int id;
            try {
                // Chuyển đổi ID từ String sang int
                id = Integer.parseInt(idString);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(view, "Please enter a valid numeric ID.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Lấy các dữ liệu còn lại
            String roomNo = view.getRoomNoField().getText();
            String roomType = (String) view.getRoomTypeCombo().getSelectedItem();
            int price = (Integer) view.getPriceSpinner().getValue();
            int totalBeds = (Integer) view.getTotalBedsSpinner().getValue();
            int availableBeds = (Integer) view.getAvailableBedsSpinner().getValue();
            String status = (String) view.getStatusCombo().getSelectedItem();

            // --- 2. Validate data ---
            if (roomNo == null || roomNo.trim().isEmpty()) {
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
            // SỬA: Truyền 'id' vào làm tham số đầu tiên (đủ 7 tham số)
            boolean success = dao.addRoom(id, roomNo, roomType, price, totalBeds, availableBeds, status);

            // --- 4. Respond to user ---
            if (success) {
                JOptionPane.showMessageDialog(view, "New room added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); // Clear the form

                // Automatically refresh the JTable in RoomView
                roomController.loadData();
            } else {
                JOptionPane.showMessageDialog(view, "Failed to add room. (ID or Room Number may already exist)", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * SỬA LỖI: Thêm code để xóa trường ID
     */
    private void clearForm() {
        view.getIdField().setText(""); // SỬA: Thêm dòng này
        view.getRoomNoField().setText("");
        view.getRoomTypeCombo().setSelectedIndex(0);
        view.getPriceSpinner().setValue(10000);
        view.getTotalBedsSpinner().setValue(1);
        view.getAvailableBedsSpinner().setValue(1);
        view.getStatusCombo().setSelectedIndex(0);
    }
}