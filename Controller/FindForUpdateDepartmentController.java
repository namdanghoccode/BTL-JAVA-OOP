package hospital_management.Controller;

import hospital_management.Model.DepartmentDAO; // Import DAO của Department
import hospital_management.View.FindForUpdateDepartmentView; // Import View tìm Department
import hospital_management.View.UpdateDepartmentView; // Import View cập nhật Department
import hospital_management.Pattern.Department; // Import đối tượng Department

import javax.swing.*;

public class FindForUpdateDepartmentController {
    private final FindForUpdateDepartmentView view;
    private final DepartmentDAO dao;
    private final ReceptionController mainController; // Cần Controller chính

    /**
     * Constructor
     */
    public FindForUpdateDepartmentController(FindForUpdateDepartmentView view, DepartmentDAO dao, ReceptionController mainController) {
        this.view = view;
        this.dao = dao;
        this.mainController = mainController;

        // Gắn trình lắng nghe
        attachListeners();
    }

    private void attachListeners() {
        // Gắn hành động cho nút "Tìm"
        view.getFindButton().addActionListener(e -> findDepartmentToUpdate());
    }

    private void findDepartmentToUpdate() {
        // 1. Lấy Department ID từ trường văn bản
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

        // 3. Gọi DAO để tìm phòng ban
        Department department = dao.getDepartmentByID(deptID);

        // 4. Xử lý kết quả
        if (department != null) {
            // 4a. TÌM THẤY PHÒNG BAN

            // Lấy UpdateDepartmentView từ controller chính (CẦN TẠO GETTER NÀY TRONG ReceptionController)
            UpdateDepartmentView updateView = mainController.getUpdateDepartmentView(); // *Giả định đã có getter này*

            // Đổ dữ liệu từ đối tượng 'department' vào form 'updateView'
            // (Chỉ truyền ID, Name, và Location theo BaseDepartmentForm đã sửa)
            updateView.setDepartmentData(
                    department.getDeptID(),
                    department.getDeptName(),
                    department.getLocation()
            );

            // Yêu cầu controller chính chuyển đổi panel
            mainController.showPanelInContentArea(updateView);

            // Xóa văn bản trong form tìm kiếm
            view.resetForm();

        } else {
            // 4b. KHÔNG TÌM THẤY PHÒNG BAN
            JOptionPane.showMessageDialog(view, "Không tìm thấy phòng ban với Mã: " + deptIDStr, "Không tìm thấy", JOptionPane.WARNING_MESSAGE);
        }
    }
}