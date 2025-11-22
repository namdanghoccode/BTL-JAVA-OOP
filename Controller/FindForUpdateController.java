package hospital_management.Controller;

import hospital_management.Model.RoomDAO;
import hospital_management.View.*;
import hospital_management.Pattern.Room;

import javax.swing.*;

public class FindForUpdateController {
    private final FindForUpdateView view;
    private final RoomDAO dao;
    private final ReceptionController mainController; // <-- Cần Controller chính

    public FindForUpdateController(FindForUpdateView view, RoomDAO dao, ReceptionController mainController) {
        this.view = view;
        this.dao = dao;
        this.mainController = mainController;

        // Gắn trình lắng nghe
        attachListeners();
    }

    private void attachListeners() {
        // Gắn hành động cho nút "Tìm"
        view.getFindButton().addActionListener(e -> findRoomToUpdate());
    }

    private void findRoomToUpdate() {
        // 1. Lấy số phòng từ trường văn bản (text field)
        String roomNo = view.getRoomNoField().getText();

        // 2. Kiểm tra (validate) dữ liệu đầu vào
        if (roomNo == null || roomNo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập số phòng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Gọi DAO để tìm phòng
        Room room = dao.getRoomByNumber(roomNo.trim());

        // 4. Xử lý kết quả
        if (room != null) {
            // 4a. TÌM THẤY PHÒNG

            // Lấy UpdateRoomView từ controller chính
            UpdateRoomView updateView = mainController.getUpdateRoomView();

            // Đổ dữ liệu từ đối tượng 'room' vào form 'updateView'
            // (Bạn đã tạo phương thức này trong UpdateRoomView.java)
            updateView.setRoomData(
                    room.getId(),
                    room.getRoomNo(),
                    room.getRoomType(),
                    room.getPrice(),
                    room.getTotalBeds(),
                    room.getAvailableBeds()
            );

            // Yêu cầu controller chính chuyển đổi panel
            mainController.showPanelInContentArea(updateView);

            // Xóa văn bản (text) trong form tìm kiếm (cho lần tìm kiếm sau)
            view.resetForm();

        } else {
            // 4b. KHÔNG TÌM THẤY PHÒNG
            JOptionPane.showMessageDialog(view, "Không tìm thấy phòng với số: " + roomNo, "Không tìm thấy", JOptionPane.WARNING_MESSAGE);
        }
    }
}