package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.*;
import Java_project.Pattern.Room;

import javax.swing.*;

public class FindForUpdateController {
    private final FindForUpdateView view;
    private final RoomDAO dao;
    private final ReceptionController mainController; // <-- Cần Controller chính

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
        // 1. Lấy số phòng từ text field
        String roomNo = view.getRoomNoField().getText();

        // 2. Kiểm tra dữ liệu đầu vào
        if (roomNo == null || roomNo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập số phòng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Gọi DAO để tìm phòng
        Room room = dao.getRoomByNumber(roomNo.trim());

        // 4. Xử lý kết quả
        if (room != null) {
            // 4a. TÌM THẤY PHÒNG

            // Lấy UpdateRoomView từ main controller
            UpdateRoomView updateView = mainController.getUpdateRoomView();

            // Đổ dữ liệu từ 'room' vào form 'updateView'
            // (Hàm này bạn đã tạo trong UpdateRoomView.java)
            updateView.setRoomData(
                    room.getId(),
                    room.getRoomNo(),
                    room.getRoomType(),
                    room.getPrice(),
                    room.getTotalBeds(),
                    room.getAvailableBeds()
            );

            // Yêu cầu main controller chuyển panel
            mainController.showPanelInContentArea(updateView);

            // Xóa text trong form tìm kiếm (để lần sau tìm tiếp)
            view.resetForm();

        } else {
            JOptionPane.showMessageDialog(view, "Không tìm thấy phòng với số: " + roomNo, "Không tìm thấy", JOptionPane.WARNING_MESSAGE);
        }
    }
}
