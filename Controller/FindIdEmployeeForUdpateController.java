// TÊN FILE: FindIdEmployeeForUdpateController.java
package hospital_management.Controller;

import hospital_management.View.FindIdEmployeeForUdpateView;
import hospital_management.View.UpdateEmployeeView; // Vẫn cần import
import hospital_management.Model.EmployeeDAO;
import hospital_management.Pattern.Employee; 

import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class FindIdEmployeeForUdpateController {
    
    private final FindIdEmployeeForUdpateView findView;
    private final EmployeeDAO employeeDAO;
    private final ReceptionController mainController; // Đây là ReceptionController

    public FindIdEmployeeForUdpateController(FindIdEmployeeForUdpateView findView, EmployeeDAO employeeDAO, ReceptionController mainController) {
        this.findView = findView;
        this.employeeDAO = employeeDAO;
        this.mainController = mainController;
        
        attachListeners();
    }

    private void attachListeners() {
        this.findView.getFindButton().addActionListener(e -> findEmployeeAndNavigate());
    }

    /**
     * ĐÃ SỬA: Tìm nhân viên và gọi ReceptionController để hiển thị form
     */
    private void findEmployeeAndNavigate() {
        String idNumber = findView.getIdNumberField().getText().trim();

        if (idNumber.isEmpty()) {
            JOptionPane.showMessageDialog(findView, "Vui lòng nhập ID nhân viên cần cập nhật.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 1. Gọi DAO để kiểm tra xem Employee có tồn tại không
        Employee employeeData = employeeDAO.getEmployeeById(idNumber);

        if (employeeData != null) {
            // 2. TÌM THẤY:
            // Không tạo UpdateView hay UpdateController mới ở đây.
            // Chỉ cần gọi phương thức helper của ReceptionController (mainController).
            // Phương thức này sẽ tự động:
            //    a. Lấy UpdateController đã được khởi tạo
            //    b. Gọi loadEmployeeData(idNumber)
            //    c. Hiển thị (swap) UpdateView panel
            mainController.showUpdateFormForEmployee(idNumber);

            // 3. Xóa trường ID cho lần tìm kiếm sau
            findView.clearForm();

        } else {
            // 4. KHÔNG TÌM THẤY
            JOptionPane.showMessageDialog(findView, "Không tìm thấy nhân viên với ID: " + idNumber, "Không tìm thấy", JOptionPane.WARNING_MESSAGE);
        }
    }
}