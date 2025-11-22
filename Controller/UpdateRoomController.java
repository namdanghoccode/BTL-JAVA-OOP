package hospital_management.Controller;

import hospital_management.Model.RoomDAO;
import hospital_management.View.UpdateRoomView; // Giả sử bạn đã có file này
import javax.swing.*;

public class UpdateRoomController {

    private final UpdateRoomView view;
    private final RoomDAO dao;
    private final RoomController roomController; // Để làm mới (refresh) JTable chính

    /**
     * Constructor cho UpdateRoomController.
     */
    public UpdateRoomController(UpdateRoomView view, RoomDAO dao, RoomController roomController) {
        this.view = view;
        this.dao = dao;
        this.roomController = roomController;

        // Gắn các trình lắng nghe
        attachListeners();
    }

    private void attachListeners() {
        // Nút "Cập nhật" (tên biến là saveButton trong UpdateRoomView)
        view.getSaveButton().addActionListener(e -> saveUpdatedRoom());

        // Nút "Hủy bỏ"
        view.getCancelButton().addActionListener(e -> resetForm());
    }

    /**
     * Lấy dữ liệu từ form, kiểm tra (validate) và gọi DAO để cập nhật CSDL.
     */
    private void saveUpdatedRoom() {
        try {
            // --- 1. Lấy dữ liệu từ View ---
            String roomNO = view.getRoomNoField().getText();
            String roomType = (String) view.getRoomTypeCombo().getSelectedItem();
            int price = (Integer) view.getPriceSpinner().getValue();
            int totalBeds = (Integer) view.getTotalBedsSpinner().getValue();
            int availableBeds = (Integer) view.getAvailableBedsSpinner().getValue();

            // --- 2. Kiểm tra (validate) dữ liệu ---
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

            // 3. Gọi DAO để cập nhật
            boolean success = dao.updateRoom(roomNO, roomType, price, totalBeds, availableBeds);

            // 4. Phản hồi cho người dùng
            if (success) {
                JOptionPane.showMessageDialog(view, "Room updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Tự động làm mới JTable bên RoomView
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
     * Đặt lại form về trạng thái ban đầu.
     */
    private void resetForm() {
        // Đặt lại các giá trị như trong constructor của UpdateRoomView
        view.getIdField().setText("(Select room to edit)");
        view.getRoomNoField().setText("");
        view.getRoomTypeCombo().setSelectedIndex(0);
        view.getPriceSpinner().setValue(10000);
        view.getTotalBedsSpinner().setValue(1);
        view.getAvailableBedsSpinner().setValue(1);
    }
}