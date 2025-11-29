package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.AddRoomView;
import javax.swing.*;

public class AddRoomController {
    private final AddRoomView view;
    private final RoomDAO dao;
    private final RoomController roomController;

    public AddRoomController(AddRoomView view, RoomDAO dao, RoomController roomController) {
        this.view = view;
        this.dao = dao;
        this.roomController = roomController;

        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveRoom());
        view.getCancelButton().addActionListener(e -> clearForm());
    }

    private void saveRoom() {
        try {
            // 1. Lấy dữ liệu từ View
            String idString = view.getIdField().getText();
            int id;
            try {
                id = Integer.parseInt(idString);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(view, "Please enter a valid numeric ID.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String roomNo = view.getRoomNoField().getText();
            String roomType = (String) view.getRoomTypeCombo().getSelectedItem();
            int price = (Integer) view.getPriceSpinner().getValue();
            int totalBeds = (Integer) view.getTotalBedsSpinner().getValue();
            int availableBeds = (Integer) view.getAvailableBedsSpinner().getValue();
            String status = (String) view.getStatusCombo().getSelectedItem();

            // 2. Validate dữ liệu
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

            // 3. Gọi DAO để thêm vào CSDL
            boolean success = dao.addRoom(id, roomNo, roomType, price, totalBeds, availableBeds, status);

            if (success) {
                JOptionPane.showMessageDialog(view, "New room added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();

                // Làm mới bảng danh sách phòng
                roomController.loadData();
            } else {
                JOptionPane.showMessageDialog(view, "Failed to add room. (ID or Room Number may already exist)", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void clearForm() {
        view.getIdField().setText("");
        view.getRoomNoField().setText("");
        view.getRoomTypeCombo().setSelectedIndex(0);
        view.getPriceSpinner().setValue(10000);
        view.getTotalBedsSpinner().setValue(1);
        view.getAvailableBedsSpinner().setValue(1);
        view.getStatusCombo().setSelectedIndex(0);
    }
}