package Java_project.Controller;

import Java_project.Model.DepartmentDAO;
import Java_project.View.AddDepartmentView;
import javax.swing.*;

public class AddDepartmentController {
    private final AddDepartmentView view;
    private final DepartmentDAO dao;
    // Controller của Department (để gọi loadData() sau khi thêm thành công)
    private final DepartmentController departmentController;

    public AddDepartmentController(AddDepartmentView view, DepartmentDAO dao, DepartmentController departmentController) {
        this.view = view;
        this.dao = dao;
        this.departmentController = departmentController;

        // Attach event listeners
        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveDepartment());
        view.getCancelButton().addActionListener(e -> clearForm());
    }

    /**
     * Lưu dữ liệu Phòng ban
     */
    private void saveDepartment() {
        try {
            // 1. Get data from View (CHỈ LẤY TÊN PHÒNG BAN VÀ VỊ TRÍ)
            String deptName = view.getDeptNameField().getText();
            String location = view.getLocationField().getText();

            // LƯU Ý: Không lấy dữ liệu HeadDoctorName và HeadDoctorID nữa

            // 2. Validate data
            if (deptName == null || deptName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter the Department Name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (location == null || location.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please enter the Location.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Bỏ phần chuyển đổi và kiểm tra Head Doctor ID

            // --- 3. Call DAO to add to database ---
            // Gọi phương thức addDepartment() mới (CẦN CHỈNH SỬA DepartmentDAO để chấp nhận ít tham số hơn)
            // Tạm thời truyền giá trị mặc định/null cho hai trường đã bỏ đi.
            String defaultHeadDoctorName = "N/A";
            int defaultHeadDoctorID = 0;

            boolean success = dao.addDepartment(deptName, location);

            // --- 4. Respond to user ---
            if (success) {
                JOptionPane.showMessageDialog(view, "New department added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm(); // Clear the form

                // Automatically refresh the JTable in DepartmentView
                departmentController.loadData();
            } else {
                JOptionPane.showMessageDialog(view, "Failed to add department. (Department Name may already exist)", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Xóa tất cả dữ liệu các trường
     */
    private void clearForm() {
        view.getDeptNameField().setText("");
        // Đã bỏ clear HeadDoctorNameField
        // Đã bỏ clear HeadDoctorIDField
        view.getLocationField().setText("");
    }
}