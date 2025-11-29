package Java_project.Controller;

import Java_project.Model.DepartmentDAO;
import Java_project.View.UpdateDepartmentView;
import javax.swing.*;

public class UpdateDepartmentController {

    // View chứa form cập nhật phòng ban
    private final UpdateDepartmentView view;
    // DAO để tương tác với cơ sở dữ liệu Department
    private final DepartmentDAO dao;
    // Controller chính để refresh lại bảng danh sách phòng ban sau khi update
    private final DepartmentController departmentController;

    public UpdateDepartmentController(UpdateDepartmentView view, DepartmentDAO dao, DepartmentController departmentController) {
        this.view = view;
        this.dao = dao;
        this.departmentController = departmentController;

        attachListeners();
    }

    // Gắn sự kiện cho các nút chức năng trên View
    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveUpdatedDepartment());

        view.getCancelButton().addActionListener(e -> resetForm());
    }

    // Thực hiện logic cập nhật thông tin phòng ban vào CSDL
    private void saveUpdatedDepartment() {
        try {
            // Lấy dữ liệu từ giao diện
            String deptIDStr = view.getDeptIDField().getText();
            String deptName = view.getDeptNameField().getText();
            String location = view.getLocationField().getText();

            // Validate dữ liệu đầu vào
            if (deptIDStr.trim().isEmpty() || deptIDStr.equals("(Select department to edit)")) {
                JOptionPane.showMessageDialog(view, "Error: Department ID not loaded. Please find a department first.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (deptName == null || deptName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Department Name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int deptID;
            try {
                deptID = Integer.parseInt(deptIDStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(view, "Error: Invalid ID format. Cannot update.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Gọi DAO để thực hiện update
            boolean success = dao.updateDepartment(
                    deptID,
                    deptName,
                    location
            );

            if (success) {
                JOptionPane.showMessageDialog(view, "Department updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Cập nhật lại bảng hiển thị
                departmentController.loadData();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(view, "Update failed. Please check if ID exists or Department Name is unique.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    // Xóa trắng form hoặc đưa về trạng thái mặc định
    private void resetForm() {
        view.getDeptIDField().setText("(Select department to edit)");
        view.getDeptNameField().setText("");
        view.getLocationField().setText("");

        view.getDeptIDField().setEditable(false);
    }
}