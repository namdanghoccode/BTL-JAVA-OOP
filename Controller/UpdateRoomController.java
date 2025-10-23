//package Java_project.Controller;
//
//import Java_project.Model.RoomDAO;
//import Java_project.View.UpdateRoomView; // Giả sử bạn đã có file này
//import javax.swing.*;
//
//public class UpdateRoomController {
//
//    private final UpdateRoomView view;
//    private final RoomDAO dao;
//    private final RoomController roomController; // Để làm mới bảng JTable chính
//
//    /**
//     * Constructor cho UpdateRoomController.
//     *
//     * @param view           View cập nhật (UpdateRoomView)
//     * @param dao            Đối tượng DAO (RoomDAO)
//     * @param roomController Controller chính (để gọi loadData() sau khi cập nhật)
//     */
//    public UpdateRoomController(UpdateRoomView view, RoomDAO dao, RoomController roomController) {
//        this.view = view;
//        this.dao = dao;
//        this.roomController = roomController;
//
//        // Gắn trình lắng nghe cho các nút
//        attachListeners();
//    }
//
//    private void attachListeners() {
//        // Nút "Cập nhật" (trong UpdateRoomView, tên biến là saveButton)
//        view.getSaveButton().addActionListener(e -> saveUpdatedRoom());
//
//        // Nút "Hủy bỏ"
//        view.getCancelButton().addActionListener(e -> resetForm());
//    }
//
//    /**
//     * Lấy dữ liệu từ form, kiểm tra và gọi DAO để cập nhật CSDL.
//     */
//    private void saveUpdatedRoom() {
//        try {
//            // --- 1. Lấy dữ liệu từ View ---;
//            String roomNO = view.getRoomNoField().getText();
//            String roomType = (String) view.getRoomTypeCombo().getSelectedItem();
//            int price = (Integer) view.getPriceSpinner().getValue();
//            int totalBeds = (Integer) view.getTotalBedsSpinner().getValue();
//            int availableBeds = (Integer) view.getAvailableBedsSpinner().getValue();
//
//            // --- 2. Xác thực (Validate) dữ liệu ---
//            if (roomNO == null || roomNO.trim().isEmpty()) {
//                JOptionPane.showMessageDialog(view, "Lỗi: Không tìm thấy Số phòng. Không thể cập nhật.", "Lỗi", JOptionPane.ERROR_MESSAGE);
//                return;
//            }
//
//            if (price <= 0) {
//                JOptionPane.showMessageDialog(view, "Giá phòng phải là một số dương.", "Lỗi", JOptionPane.ERROR_MESSAGE);
//                return;
//            }
//            if (availableBeds > totalBeds) {
//                JOptionPane.showMessageDialog(view, "Số giường trống không thể lớn hơn tổng số giường.", "Lỗi", JOptionPane.ERROR_MESSAGE);
//                return;
//            }
//
//            // --- 3. Gọi DAO để cập nhật ---
//            // Lưu ý: Chúng ta không cập nhật RoomNo
//            boolean success = dao.updateRoom(roomNO, roomType, price, totalBeds, availableBeds);
//
//            // --- 4. Phản hồi cho người dùng ---
//            if (success) {
//                JOptionPane.showMessageDialog(view, "Cập nhật phòng thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
//
//                // Tự động làm mới JTable bên RoomView
//                roomController.loadData();
//            } else {
//                JOptionPane.showMessageDialog(view, "Cập nhật thất bại. Vui lòng thử lại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
//            }
//
//        } catch (NumberFormatException e) {
//            JOptionPane.showMessageDialog(view, "Lỗi: ID phòng không hợp lệ. Không thể cập nhật.", "Lỗi", JOptionPane.ERROR_MESSAGE);
//        } catch (Exception e) {
//            JOptionPane.showMessageDialog(view, "Đã xảy ra lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
//            e.printStackTrace();
//        }
//    }
//
//    /**
//     * Đặt lại form về trạng thái ban đầu.
//     * (Hàm này có thể được tùy chỉnh, vd: chuyển về panel RoomView)
//     */
//    private void resetForm() {
//        // Đặt lại các giá trị như trong constructor của UpdateRoomView
//        view.getIdField().setText("(Chọn phòng để sửa)");
//        view.getRoomNoField().setText("");
//        view.getRoomTypeCombo().setSelectedIndex(0);
//        view.getPriceSpinner().setValue(10000);
//        view.getTotalBedsSpinner().setValue(1);
//        view.getAvailableBedsSpinner().setValue(1);
//    }
//}
