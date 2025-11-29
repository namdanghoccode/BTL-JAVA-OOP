package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.UpdateRoomView;
import javax.swing.*;

public class UpdateRoomController {

    // View chứa form cập nhật phòng
    private final UpdateRoomView view;
    // DAO tương tác dữ liệu phòng
    private final RoomDAO dao;
    // Controller để refresh bảng phòng
    private final RoomController roomController;

    public UpdateRoomController(UpdateRoomView view, RoomDAO dao, RoomController roomController) {
        this.view = view;
        this.dao = dao;
        this.roomController = roomController;

        attachListeners();
    }

    // Gắn sự kiện cho các nút
    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveUpdatedRoom());

        view.getCancelButton().addActionListener(e -> resetForm());
    }

    // Lưu thông tin phòng đã cập nhật
    private void saveUpdatedRoom() {
        try {
            String roomNO = view.getRoomNoField().getText();
            String roomType = (String) view.getRoomTypeCombo().getSelectedItem();
            int price = (Integer) view.getPriceSpinner().getValue();
            int totalBeds = (Integer) view.getTotalBedsSpinner().getValue();
            int availableBeds = (Integer) view.getAvailableBedsSpinner().getValue();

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

            boolean success = dao.updateRoom(roomNO, roomType, price, totalBeds, availableBeds);

            if (success) {
                JOptionPane.showMessageDialog(view, "Room updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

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

    // Đưa form về trạng thái mặc định
    private void resetForm() {
        view.getIdField().setText("(Select room to edit)");
        view.getRoomNoField().setText("");
        view.getRoomTypeCombo().setSelectedIndex(0);
        view.getPriceSpinner().setValue(10000);
        view.getTotalBedsSpinner().setValue(1);
        view.getAvailableBedsSpinner().setValue(1);
    }
}