package hospital_management.Controller;

import hospital_management.Model.DepartmentDAO; // Import DAO của Department
import hospital_management.View.UpdateDepartmentView; // Import View cập nhật Department
import javax.swing.*;

public class UpdateDepartmentController {

    private final UpdateDepartmentView view;
    private final DepartmentDAO dao;
    private final DepartmentController departmentController; // Để làm mới (refresh) JTable chính

    /**
     * Constructor cho UpdateDepartmentController.
     */
    public UpdateDepartmentController(UpdateDepartmentView view, DepartmentDAO dao, DepartmentController departmentController) {
        this.view = view;
        this.dao = dao;
        this.departmentController = departmentController;

        // Gắn các trình lắng nghe
        attachListeners();
    }

    private void attachListeners() {
        // Nút "Cập nhật" (tên biến là saveButton trong UpdateDepartmentView)
        view.getSaveButton().addActionListener(e -> saveUpdatedDepartment());

        // Nút "Hủy bỏ"
        view.getCancelButton().addActionListener(e -> resetForm());
    }

    /**
     * Lấy dữ liệu từ form, kiểm tra (validate) và gọi DAO để cập nhật CSDL.
     */
    private void saveUpdatedDepartment() {
        try {
            // --- 1. Lấy dữ liệu từ View ---
            String deptIDStr = view.getDeptIDField().getText();
            String deptName = view.getDeptNameField().getText();
            String location = view.getLocationField().getText();

            // --- 2. Kiểm tra (validate) dữ liệu ---
            // Cập nhật: Kiểm tra nếu ID không được tải vào (sử dụng placeholder mới)
            if (deptIDStr.trim().isEmpty() || deptIDStr.equals("(Select department to edit)")) {
                JOptionPane.showMessageDialog(view, "Error: Department ID not loaded. Please find a department first.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (deptName == null || deptName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Department Name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int deptID = Integer.parseInt(deptIDStr);
            try {
                deptID = Integer.parseInt(deptIDStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(view, "Error: Invalid ID format. Cannot update.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // --- 3. Gọi DAO để cập nhật ---

            // Vẫn dùng phương thức 5 tham số của DAO, truyền giá trị mặc định cho Head Doctor
            String defaultHeadDoctorName = "N/A";
            int defaultHeadDoctorID = 0;

            boolean success = dao.updateDepartment(
                    deptID,
                    deptName,
                    location
            );

            // 4. Phản hồi cho người dùng
            if (success) {
                JOptionPane.showMessageDialog(view, "Department updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Tự động làm mới JTable bên DepartmentView
                departmentController.loadData();
                resetForm(); // Reset form sau khi cập nhật thành công
            } else {
                JOptionPane.showMessageDialog(view, "Update failed. Please check if ID exists or Department Name is unique.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Đặt lại form về trạng thái ban đầu.
     */
    private void resetForm() {
        // CẬP NHẬT: Thay thế placeholder "Auto create" bằng hướng dẫn hoặc để trống
        view.getDeptIDField().setText("(Select department to edit)"); // Đặt placeholder mới
        view.getDeptNameField().setText("");
        view.getLocationField().setText("");

        // Đảm bảo trường ID luôn không cho sửa khi form ở trạng thái reset
        view.getDeptIDField().setEditable(false);
    }
}