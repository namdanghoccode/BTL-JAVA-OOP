package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.DeleteRoomView;

import javax.swing.*;

public class DeleteRoomController {
    private final DeleteRoomView view;
    private final RoomDAO dao;
    private final RoomController roomController;

    public DeleteRoomController(DeleteRoomView view, RoomDAO dao, RoomController roomController) {
        this.view = view;
        this.dao = dao;
        this.roomController = roomController;

        attachListeners();
    }

    private void attachListeners() {
        view.getDeleteButton().addActionListener(e -> processDelete());
    }

    private void processDelete() {
        String roomNo = view.getRoomNoField().getText();

        if (roomNo == null || roomNo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please enter the Room Number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Xác nhận xóa
        int choice = JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to delete room '" + roomNo + "'?\nThis action cannot be undone.",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        // Thực hiện xóa qua DAO
        boolean success = dao.deleteRoom(roomNo.trim());

        if (success) {
            JOptionPane.showMessageDialog(view, "Room '" + roomNo + "' has been deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // Làm mới bảng danh sách phòng
            if (roomController != null) {
                roomController.loadData();
            }

            view.resetForm();
        } else {
            JOptionPane.showMessageDialog(view, "Delete failed. Room '" + roomNo + "' not found or a database error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}