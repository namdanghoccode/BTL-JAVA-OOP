package hospital_management.Controller;

import hospital_management.Model.RoomDAO;
import hospital_management.View.DeleteRoomView;

import javax.swing.*;

public class DeleteRoomController {
    private final DeleteRoomView view;
    private final RoomDAO dao;
    private final RoomController roomController; // Cần để làm mới (refresh) JTable

    public DeleteRoomController(DeleteRoomView view, RoomDAO dao, RoomController roomController) {
        this.view = view;
        this.dao = dao;
        this.roomController = roomController;

        // Gắn trình lắng nghe sự kiện ngay khi khởi tạo
        attachListeners();
    }

    /**
     * Gắn trình lắng nghe cho nút "Xóa".
     */
    private void attachListeners() {
        view.getDeleteButton().addActionListener(e -> processDelete());
    }

    /**
     * Xử lý toàn bộ logic khi người dùng nhấn nút "Xóa".
     */
    private void processDelete() {
        // 1. Lấy số phòng từ trường văn bản (text field)
        String roomNo = view.getRoomNoField().getText();

        // 2. Kiểm tra (validate) dữ liệu đầu vào
        if (roomNo == null || roomNo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please enter the Room Number.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. HỎI XÁC NHẬN (Bước quan trọng nhất khi xóa)
        int choice = JOptionPane.showConfirmDialog(
                view, // Hiển thị dialog đè lên panel hiện tại
                "Are you sure you want to delete room '" + roomNo + "'?\nThis action cannot be undone.",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        // 4. Nếu người dùng không chọn "YES", thì dừng lại
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        // 5. Gọi DAO để thực hiện xóa
        boolean success = dao.deleteRoom(roomNo.trim());

        // 6. Thông báo kết quả cho người dùng
        if (success) {
            JOptionPane.showMessageDialog(view, "Room '" + roomNo + "' has been deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // Tự động làm mới JTable ở panel "All Room Info"
            if (roomController != null) {
                roomController.loadData();
            }

            // Xóa văn bản (text) khỏi trường tìm kiếm
            view.resetForm();
        } else {
            JOptionPane.showMessageDialog(view, "Delete failed. Room '" + roomNo + "' not found or a database error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}