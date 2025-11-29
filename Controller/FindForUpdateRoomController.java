package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.*;
import Java_project.Objects.Room;

import javax.swing.*;

public class FindForUpdateRoomController {
    // View tìm kiếm phòng cần sửa
    private final FindForUpdateView view;
    // Đối tượng truy cập dữ liệu phòng
    private final RoomDAO dao;
    // Controller chính để chuyển đổi màn hình
    private final MainAdminController mainController;

    public FindForUpdateRoomController(FindForUpdateView view, RoomDAO dao, MainAdminController mainController) {
        this.view = view;
        this.dao = dao;
        this.mainController = mainController;

        attachListeners();
    }

    // Gán sự kiện cho các nút trong view
    private void attachListeners() {
        view.getFindButton().addActionListener(e -> findRoomToUpdate());
    }

    // Tìm kiếm phòng theo số phòng và chuyển sang màn hình cập nhật nếu tìm thấy
    private void findRoomToUpdate() {
        String roomNo = view.getRoomNoField().getText();

        if (roomNo == null || roomNo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập số phòng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Room room = dao.getRoomByNumber(roomNo.trim());

        if (room != null) {
            UpdateRoomView updateView = mainController.getUpdateRoomView();

            updateView.setRoomData(
                    room.getId(),
                    room.getRoomNo(),
                    room.getRoomType(),
                    room.getPrice(),
                    room.getTotalBeds(),
                    room.getAvailableBeds()
            );

            mainController.showPanelInContentArea(updateView);

            view.resetForm();

        } else {
            JOptionPane.showMessageDialog(view, "Không tìm thấy phòng với số: " + roomNo, "Không tìm thấy", JOptionPane.WARNING_MESSAGE);
        }
    }
}