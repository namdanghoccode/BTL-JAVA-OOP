package Java_project.Controller;

import Java_project.Model.DepartmentDAO;
import Java_project.View.DeleteDepartmentView;
import Java_project.Model.EmployeeDAO;
import Java_project.Objects.Department;
import Java_project.Controller.EmployeeInforController;

import javax.swing.*;

public class DeleteDepartmentController {
    private final DeleteDepartmentView view;
    private final DepartmentDAO departmentDAO;
    private final DepartmentController departmentController;
    private final EmployeeDAO employeeDAO;
    private final EmployeeInforController employeeInforController;

    // Constructor nhận các view và DAO cần thiết để thực hiện xóa và làm mới dữ liệu
    public DeleteDepartmentController(DeleteDepartmentView view, DepartmentDAO departmentDAO,
                                      DepartmentController departmentController,
                                      EmployeeDAO employeeDAO,
                                      EmployeeInforController employeeInforController) {
        this.view = view;
        this.departmentDAO = departmentDAO;
        this.departmentController = departmentController;
        this.employeeDAO = employeeDAO;
        this.employeeInforController = employeeInforController;

        attachListeners();
    }

    private void attachListeners() {
        view.getDeleteButton().addActionListener(e -> processDelete());
    }

    // Xử lý logic xóa phòng ban và ngắt kết nối nhân viên
    private void processDelete() {
        // 1. Lấy và kiểm tra ID phòng ban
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

        // 2. Xác nhận xóa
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

        // 3. Lấy tên Department trước khi xóa để xử lý nhân viên
        Department deptToDelete = departmentDAO.getDepartmentByID(deptID);

        if (deptToDelete == null) {
            JOptionPane.showMessageDialog(view, "Lỗi: Không tìm thấy phòng ban với Mã: " + deptID, "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String deptName = deptToDelete.getDeptName();

        // 4. Thực hiện ngắt kết nối Employee khỏi phòng ban này
        boolean unlinkSuccess = employeeDAO.unlinkEmployeesFromDepartment(deptName);

        if (!unlinkSuccess) {
            JOptionPane.showMessageDialog(view, "Đã xảy ra lỗi khi cập nhật nhân viên.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 5. Xóa Department khỏi cơ sở dữ liệu
        boolean deleteSuccess = departmentDAO.deleteDepartment(deptID);

        // 6. Thông báo và làm mới giao diện
        if (deleteSuccess) {
            JOptionPane.showMessageDialog(view, "Phòng ban có Mã '" + deptID + "' đã được xóa thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);

            departmentController.loadData();
            employeeInforController.refreshEmployeeData();

            view.resetForm();
        } else {
            JOptionPane.showMessageDialog(view, "Xóa thất bại. Phòng ban có Mã '" + deptID + "' không tìm thấy hoặc có lỗi CSDL xảy ra.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}