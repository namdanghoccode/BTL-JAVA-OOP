// TÊN FILE: DeleteDepartmentController.java
package hospital_management.Controller;

import hospital_management.Model.DepartmentDAO;
import hospital_management.View.DeleteDepartmentView;
// THÊM MỚI (1): Import các file cần thiết
import hospital_management.Model.EmployeeDAO;
import hospital_management.Pattern.Department;
import hospital_management.Controller.EmployeeInforController; // Cần import

import javax.swing.*;

public class DeleteDepartmentController {
    private final DeleteDepartmentView view;
    private final DepartmentDAO departmentDAO; 
    private final DepartmentController departmentController; 
    
    // THÊM MỚI (2): Thêm EmployeeDAO và Controller
    private final EmployeeDAO employeeDAO;
    private final EmployeeInforController employeeInforController; 

    // SỬA ĐỔI (3): Cập nhật Constructor để nhận 5 tham số
    public DeleteDepartmentController(DeleteDepartmentView view, DepartmentDAO departmentDAO, 
                                    DepartmentController departmentController, 
                                    EmployeeDAO employeeDAO, 
                                    EmployeeInforController employeeInforController) {
        this.view = view;
        this.departmentDAO = departmentDAO; 
        this.departmentController = departmentController;
        this.employeeDAO = employeeDAO; // Gán
        this.employeeInforController = employeeInforController; // Gán

        attachListeners();
    }

    private void attachListeners() {
        view.getDeleteButton().addActionListener(e -> processDelete());
    }

    /**
     * SỬA ĐỔI (4): Xử lý logic xóa (thêm bước ngắt kết nối)
     */
    private void processDelete() {
        // 1. Lấy ID (Giữ nguyên)
        String deptIDStr = view.getDeptIDField().getText();

        // 2. Validate (Giữ nguyên)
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

        // 3. HỎI XÁC NHẬN (Giữ nguyên)
        int choice = JOptionPane.showConfirmDialog(
                view,
                "Bạn có chắc chắn muốn xóa phòng ban có Mã '" + deptID + "'?\n(Các nhân viên thuộc khoa này sẽ bị ngắt kết nối)",
                "Xác nhận Xóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        // 4. (THÊM MỚI) Lấy tên Department TRƯỚC KHI XÓA
        Department deptToDelete = departmentDAO.getDepartmentByID(deptID);
        
        if (deptToDelete == null) {
            JOptionPane.showMessageDialog(view, "Lỗi: Không tìm thấy phòng ban với Mã: " + deptID, "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String deptName = deptToDelete.getDeptName();

        // 5. (THÊM MỚI) Thực hiện ngắt kết nối Employee
        // (Chúng ta cần thêm phương thức này vào EmployeeDAO)
        boolean unlinkSuccess = employeeDAO.unlinkEmployeesFromDepartment(deptName);

        if (!unlinkSuccess) {
            JOptionPane.showMessageDialog(view, "Đã xảy ra lỗi khi cập nhật nhân viên.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return; // Dừng lại nếu không thể ngắt kết nối
        }

        // 6. (Giữ nguyên) Gọi DAO để thực hiện xóa Department
        boolean deleteSuccess = departmentDAO.deleteDepartment(deptID);

        // 7. Thông báo kết quả
        if (deleteSuccess) {
            JOptionPane.showMessageDialog(view, "Phòng ban có Mã '" + deptID + "' đã được xóa thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);

            // Tự động làm mới CẢ HAI bảng
            departmentController.loadData();
            employeeInforController.refreshEmployeeData();

            view.resetForm();
        } else {
            JOptionPane.showMessageDialog(view, "Xóa thất bại. Phòng ban có Mã '" + deptID + "' không tìm thấy hoặc có lỗi CSDL xảy ra.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}