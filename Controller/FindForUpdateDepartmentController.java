package Java_project.Controller;

import Java_project.Model.DepartmentDAO;
import Java_project.View.FindForUpdateDepartmentView;
import Java_project.View.UpdateDepartmentView;
import Java_project.Objects.Department;

import javax.swing.*;

public class FindForUpdateDepartmentController {
    // View tìm kiếm phòng ban
    private final FindForUpdateDepartmentView view;
    // Đối tượng truy cập dữ liệu phòng ban
    private final DepartmentDAO dao;
    // Controller chính để chuyển đổi màn hình
    private final MainAdminController mainController;

    public FindForUpdateDepartmentController(FindForUpdateDepartmentView view, DepartmentDAO dao, MainAdminController mainController) {
        this.view = view;
        this.dao = dao;
        this.mainController = mainController;

        attachListeners();
    }

    // Gán sự kiện cho nút tìm kiếm
    private void attachListeners() {
        view.getFindButton().addActionListener(e -> findDepartmentToUpdate());
    }

    // Tìm kiếm phòng ban theo ID và chuyển sang màn hình cập nhật
    private void findDepartmentToUpdate() {
        String deptIDStr = view.getDeptIDField().getText();

        if (deptIDStr == null || deptIDStr.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập Mã phòng ban (Department ID).", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int deptID;
        try {
            deptID = Integer.parseInt(deptIDStr.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Mã phòng ban phải là một số hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Department department = dao.getDepartmentByID(deptID);

        if (department != null) {
            UpdateDepartmentView updateView = mainController.getUpdateDepartmentView();

            updateView.setDepartmentData(
                    department.getDeptID(),
                    department.getDeptName(),
                    department.getLocation()
            );

            mainController.showPanelInContentArea(updateView);

            view.resetForm();

        } else {
            JOptionPane.showMessageDialog(view, "Không tìm thấy phòng ban với Mã: " + deptIDStr, "Không tìm thấy", JOptionPane.WARNING_MESSAGE);
        }
    }
}