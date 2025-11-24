package Java_project.Controller;

import Java_project.View.FindIdEmployeeForUdpateView;
import Java_project.View.UpdateEmployeeView; // Import View cập nhật
import Java_project.Model.EmployeeDAO;
import Java_project.Pattern.Employee;

import javax.swing.*;

public class FindForUdpateEmployeeController {

    private final FindIdEmployeeForUdpateView findView;
    private final EmployeeDAO employeeDAO;
    private final ReceptionAdminController mainController;

    public FindForUdpateEmployeeController(FindIdEmployeeForUdpateView findView, EmployeeDAO employeeDAO, ReceptionAdminController mainController) {
        this.findView = findView;
        this.employeeDAO = employeeDAO;
        this.mainController = mainController;

        attachListeners();
    }

    private void attachListeners() {
        this.findView.getFindButton().addActionListener(e -> findEmployeeAndNavigate());
    }

    /**
     * LOGIC CHUẨN MẪU ROOM: Tìm -> Lấy View -> Đổ dữ liệu -> Hiển thị
     */
    private void findEmployeeAndNavigate() {
        // 1. Lấy ID từ view
        String idNumber = findView.getIdNumberField().getText().trim();

        // 2. Validate
        if (idNumber.isEmpty()) {
            JOptionPane.showMessageDialog(findView, "Vui lòng nhập ID nhân viên cần cập nhật.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Tìm kiếm trong CSDL
        Employee employee = employeeDAO.getEmployeeById(idNumber);

        // 4. Xử lý kết quả
        if (employee != null) {
            // 4a. TÌM THẤY

            // --- BƯỚC A: Lấy UpdateEmployeeView từ MainController ---
            UpdateEmployeeView updateView = mainController.getUpdateEmployeeView();

            // --- BƯỚC B: Đổ dữ liệu trực tiếp vào View (Dùng hàm mới tạo ở trên) ---
            updateView.setEmployeeData(
                    employee.getIdNumber(),
                    employee.getName(),
                    employee.getDob().toString(), // Chuyển Date sang String
                    employee.getGender(),
                    employee.getAddress(),
                    employee.getPosition(),
                    employee.getDeptName(),
                    employee.getSalary()
            );

            // --- BƯỚC C: Yêu cầu MainController hiển thị View ---
            mainController.showPanelInContentArea(updateView);

            // Xóa form tìm kiếm
            findView.clearForm();

        } else {
            // 4b. KHÔNG TÌM THẤY
            JOptionPane.showMessageDialog(findView, "Không tìm thấy nhân viên với ID: " + idNumber, "Không tìm thấy", JOptionPane.WARNING_MESSAGE);
        }
    }
}