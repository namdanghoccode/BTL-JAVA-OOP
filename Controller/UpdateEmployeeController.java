// TÊN FILE: UpdateEmployeeController.java
package hospital_management.Controller;

import hospital_management.View.UpdateEmployeeView;
import hospital_management.Model.EmployeeDAO;
// Import các file cần thiết cho logic mới
import hospital_management.Model.DepartmentDAO;
import hospital_management.Controller.DepartmentController;
import hospital_management.Pattern.Employee; 

import javax.swing.JOptionPane;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.LocalDate;
import java.util.Map;
import java.util.List;
// Import cần cho việc tạo đối tượng Employee
import java.math.BigDecimal;
import java.sql.Date;

public class UpdateEmployeeController {
    
    private final UpdateEmployeeView view;
    private final EmployeeDAO employeeDAO;
    private final DepartmentDAO departmentDAO;
    private final DepartmentController departmentController;

    // Constructor đã được cập nhật
    public UpdateEmployeeController(UpdateEmployeeView view, EmployeeDAO employeeDAO, DepartmentDAO departmentDAO, DepartmentController departmentController) {
        this.view = view;
        this.employeeDAO = employeeDAO;
        this.departmentDAO = departmentDAO;
        this.departmentController = departmentController;
        
        loadDepartmentNames();
        initListeners();
    }

    private void initListeners() {
        this.view.getUpdateButton().addActionListener(e -> handleUpdateEmployee());
    }

    public void loadDepartmentNames() {
        // Sử dụng employeeDAO
        List<String> departments = employeeDAO.getAllDepartmentNames();
        
        if (departments != null && !departments.isEmpty()) {
            view.setDepartmentList(departments);
        } else {
            JOptionPane.showMessageDialog(view, "Không thể tải danh sách phòng ban.", "Lỗi Dữ Liệu", JOptionPane.ERROR_MESSAGE);
            view.getUpdateButton().setEnabled(false);
        }
    }
    
    /**
     * Nạp dữ liệu từ DAO (sử dụng đối tượng Employee).
     */
    public void loadEmployeeData(String idNumber) {
        // Sử dụng employeeDAO
        Employee employee = employeeDAO.getEmployeeById(idNumber);
        
        if (employee != null) {
            // Đổ dữ liệu vào View
            view.getIdNumberField().setText(employee.getIdNumber());
            
            // DÒNG NÀY ĐÃ ĐƯỢC SỬA (XÓA CHỮ 'V' THỪA)
            view.getNameField().setText(employee.getName());
            
            view.getAddressField().setText(employee.getAddress());
            view.getPositionField().setText(employee.getPosition());
            
            view.getSalaryField().setText(employee.getSalary().toString());
            view.getDobField().setText(employee.getDob().toString()); 
            
            if ("Male".equals(employee.getGender())) {
                view.getMaleRadio().setSelected(true);
            } else if ("Female".equals(employee.getGender())) {
                view.getFemaleRadio().setSelected(true);
            }
            
            view.getDeptNameComboBox().setSelectedItem(employee.getDeptName());
            
        } else {
            JOptionPane.showMessageDialog(view, "Lỗi nội bộ: Không tìm thấy dữ liệu nhân viên.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            view.getUpdateButton().setEnabled(false);
        }
    }

    /**
     * Xử lý Cập nhật Nhân viên (thêm logic Head Doctor)
     */
    private void handleUpdateEmployee() {
        // 1. Thu thập dữ liệu
        String idNumber = view.getIdNumberField().getText().trim();
        String name = view.getNameField().getText().trim();
        String address = view.getAddressField().getText().trim();
        String gender = view.getSelectedGender();
        String dobString = view.getDobField().getText().trim();
        String position = view.getPositionField().getText().trim();
        String deptName = view.getSelectedDepartment(); 
        String salaryString = view.getSalaryField().getText().trim(); 

        // 2. Validate
        if (idNumber.isEmpty() || name.isEmpty() || address.isEmpty() || 
            dobString.isEmpty() || position.isEmpty() || salaryString.isEmpty() || 
            gender == null || deptName == null) {
            JOptionPane.showMessageDialog(view, "Vui lòng điền đầy đủ và chính xác tất cả các trường.", "Lỗi Thiếu Thông Tin", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. Validate và Chuyển đổi Kiểu dữ liệu
        BigDecimal salary;
        try {
            salary = new BigDecimal(salaryString);
            if (salary.compareTo(BigDecimal.ZERO) < 0) {
                 JOptionPane.showMessageDialog(view, "Lương phải là giá trị không âm.", "Lỗi Định Dạng", JOptionPane.WARNING_MESSAGE);
                 return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Lương phải là một giá trị số hợp lệ.", "Lỗi Định Dạng", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Date dob;
        try {
            LocalDate localDate = LocalDate.parse(dobString, DateTimeFormatter.ofPattern("yyyy-MM-dd")); 
            dob = Date.valueOf(localDate); 
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(view, "Ngày sinh (DoB) không đúng định dạng YYYY-MM-DD.", "Lỗi Định Dạng", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 4. Tạo đối tượng Employee
        Employee updatedEmployee = new Employee(
            idNumber, name, address, gender, dob, position, deptName, salary
        );

        // 5. GỌI MODEL ĐỂ CẬP NHẬT DỮ LIỆU
        boolean success = employeeDAO.updateEmployee(updatedEmployee);

        // 6. Phản hồi người dùng
        if (success) {
            JOptionPane.showMessageDialog(view, "Cập nhật nhân viên " + idNumber + " thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);

            // 7. LOGIC TỰ ĐỘNG CẬP NHẬT HEAD DOCTOR
            if (position.equals("Head Doctor")) {
                boolean updateDeptSuccess = departmentDAO.updateHeadDoctor(deptName, idNumber, name);
                if (updateDeptSuccess) {
                    departmentController.loadData();
                    System.out.println("LOG: Đã tự động cập nhật Trưởng khoa cho phòng: " + deptName);
                } else {
                    System.err.println("LOG_ERROR: Cập nhật Employee thành công, nhưng cập nhật Head Doctor thất bại.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(view, "Cập nhật nhân viên thất bại. Kiểm tra lại dữ liệu hoặc kết nối.", "Lỗi Cập Nhật", JOptionPane.ERROR_MESSAGE);
        }
    }
}