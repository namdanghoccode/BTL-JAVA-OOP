package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.AddRoomView;
import javax.swing.*;

public class AddRoomController {
    private final AddRoomView view;
    private final RoomDAO dao;
    private final RoomController roomController; // Để làm mới bảng sau khi thêm

    public AddRoomController(AddRoomView view, RoomDAO dao, RoomController roomController) {
        this.view = view;
        this.dao = dao;
        this.roomController = roomController;

        // Gắn các trình lắng nghe sự kiện
        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveRoom());
        view.getCancelButton().addActionListener(e -> clearForm());
    }

    private void saveRoom() {
        try {
            // --- 1. Lấy dữ liệu từ View (bao gồm cả RoomNo) ---
            String roomNo = view.getRoomNoField().getText(); // <-- Lấy dữ liệu mới
            String roomType = (String) view.getRoomTypeCombo().getSelectedItem();
            int price = (Integer) view.getPriceSpinner().getValue();
            int totalBeds = (Integer) view.getTotalBedsSpinner().getValue();
            int availableBeds = (Integer) view.getAvailableBedsSpinner().getValue();
            String status = (String) view.getStatusCombo().getSelectedItem();

            // --- 2. Xác thực (Validate) dữ liệu ---
            if (roomNo == null || roomNo.trim().isEmpty()) { // <-- Kiểm tra RoomNo
                JOptionPane.showMessageDialog(view, "Vui lòng nhập Số phòng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (price <= 0) {
                JOptionPane.showMessageDialog(view, "Giá phòng phải là một số dương.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (availableBeds > totalBeds) {
                JOptionPane.showMessageDialog(view, "Số giường trống không thể lớn hơn tổng số giường.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // --- 3. Gọi DAO để thêm vào CSDL ---
            boolean success = dao.addRoom(roomNo, roomType, price, totalBeds, availableBeds, status);

            // --- 4. Phản hồi cho người dùng ---
            if (success) {
                JOptionPane.showMessageDialog(view, "Thêm phòng mới thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); // Xóa form

                // Tự động làm mới JTable bên RoomView
                roomController.loadData();
            } else {
                JOptionPane.showMessageDialog(view, "Thêm phòng thất bại. (Có thể Số phòng đã tồn tại)", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Đã xảy ra lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Đặt lại tất cả các trường trong form về giá trị mặc định.
     */
    private void clearForm() {
        view.getRoomNoField().setText(""); // <-- Xóa RoomNo
        view.getRoomTypeCombo().setSelectedIndex(0);
        view.getPriceSpinner().setValue(10000);
        view.getTotalBedsSpinner().setValue(1);
        view.getAvailableBedsSpinner().setValue(1);
        view.getStatusCombo().setSelectedIndex(0);
    }
}
