package Java_project.Controller;

import Java_project.Model.DepartmentDAO; // Import DAO của Department
import Java_project.View.DeleteDepartmentView; // Import View xóa Department

import javax.swing.*;

public class DeleteDepartmentController {
    private final DeleteDepartmentView view;
    private final DepartmentDAO dao;
    private final DepartmentController departmentController; // Cần để làm mới (refresh) JTable

    public DeleteDepartmentController(DeleteDepartmentView view, DepartmentDAO dao, DepartmentController departmentController) {
        this.view = view;
        this.dao = dao;
        this.departmentController = departmentController;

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
     * Xử lý toàn bộ logic khi người dùng nhấn nút "Xóa" Phòng ban.
     */
    private void processDelete() {
        // 1. Lấy ID phòng ban từ trường văn bản
        String deptIDStr = view.getDeptIDField().getText();

        // 2. Kiểm tra (validate) dữ liệu đầu vào
        if (deptIDStr == null || deptIDStr.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập Mã phòng ban (Department ID).", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int deptID;
        try {
            // Chuyển đổi ID từ String sang int
            deptID = Integer.parseInt(deptIDStr.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Mã phòng ban phải là một số hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. HỎI XÁC NHẬN (Bước quan trọng nhất khi xóa)
        int choice = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc chắn muốn xóa phòng ban có Mã '" + deptID + "'?\nHành động này không thể hoàn tác.",
                "Xác nhận Xóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        // 4. Nếu người dùng không chọn "YES", thì dừng lại
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        // 5. Gọi DAO để thực hiện xóa
        boolean success = dao.deleteDepartment(deptID);

        // 6. Thông báo kết quả cho người dùng
        if (success) {
            JOptionPane.showMessageDialog(view, "Phòng ban có Mã '" + deptID + "' đã được xóa thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);

            // Tự động làm mới JTable ở panel "All Department Info"
            if (departmentController != null) {
                departmentController.loadData();
            }

            // Xóa văn bản khỏi trường tìm kiếm
            view.resetForm();
        } else {
            JOptionPane.showMessageDialog(view, "Xóa thất bại. Phòng ban có Mã '" + deptID + "' không tìm thấy hoặc có lỗi CSDL xảy ra.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}