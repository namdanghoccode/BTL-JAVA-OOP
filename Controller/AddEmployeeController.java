// TÊN FILE: AddEmployeeController.java
package hospital_management.Controller;

import hospital_management.View.AddEmployeeView;
import hospital_management.Model.EmployeeDAO;
// THÊM IMPORT (1): Import các file cần thiết cho logic mới
import hospital_management.Model.DepartmentDAO; 
import hospital_management.Controller.DepartmentController; 
import hospital_management.Pattern.Employee; 

import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

// THÊM IMPORT (2): Cần cho việc tạo đối tượng Employee
import java.math.BigDecimal;
import java.sql.Date; 

/**
 * Controller: Điều phối luồng dữ liệu cho chức năng Thêm nhân viên.
 * (Đã được refactor để tự động cập nhật Head Doctor)
 */
public class AddEmployeeController {
    
    private final AddEmployeeView view;
    // SỬA ĐỔI (1): Đổi tên 'model' thành 'employeeDAO' cho rõ ràng
    private final EmployeeDAO employeeDAO;
    
    // THÊM MỚI (2): Thêm DAO và Controller cho Department
    private final DepartmentDAO departmentDAO;
    private final DepartmentController departmentController;

    // SỬA ĐỔI (3): Cập nhật Constructor để nhận các đối tượng mới
    public AddEmployeeController(AddEmployeeView view, EmployeeDAO employeeDAO, DepartmentDAO departmentDAO, DepartmentController departmentController) {
        this.view = view;
        this.employeeDAO = employeeDAO; // Đã đổi tên
        this.departmentDAO = departmentDAO; // Gán đối tượng mới
        this.departmentController = departmentController; // Gán đối tượng mới
        
        initListeners();
        loadDepartmentNames(); 
    }

    // (Phương thức này giữ nguyên)
    private void initListeners() {
        this.view.getAddButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddEmployee();
            }
        });
    }

    // SỬA ĐỔI (4): Sử dụng 'employeeDAO'
    public void loadDepartmentNames() {
        // Sử dụng employeeDAO thay vì 'model'
        List<String> departments = employeeDAO.getAllDepartmentNames();
        
        if (departments != null && !departments.isEmpty()) {
            view.setDepartmentList(departments);
        } else {
            JOptionPane.showMessageDialog(view, 
                "Không thể tải danh sách phòng ban.", 
                "Lỗi Dữ Liệu", JOptionPane.ERROR_MESSAGE);
            view.getAddButton().setEnabled(false);
        }
    }

    /**
     * ĐÃ SỬA: Phương thức xử lý Thêm Nhân viên (thêm logic Head Doctor)
     */
    private void handleAddEmployee() {
        // 1. Thu thập dữ liệu (Giữ nguyên)
        String idNumber = view.getIdNumberField().getText().trim();
        String name = view.getNameField().getText().trim();
        String address = view.getAddressField().getText().trim();
        String gender = view.getSelectedGender();
        String dobString = view.getDobField().getText().trim(); 
        String position = view.getPositionField().getText().trim();
        String deptName = view.getSelectedDepartment(); 
        String salaryString = view.getSalaryField().getText().trim(); 

        // 2. Kiểm tra các trường bắt buộc (Giữ nguyên)
        if (idNumber.isEmpty() || name.isEmpty() || address.isEmpty() || 
            dobString.isEmpty() || position.isEmpty() || salaryString.isEmpty() ||
            gender == null || deptName == null) {
            JOptionPane.showMessageDialog(view, "Vui lòng điền đầy đủ tất cả các trường.", "Lỗi Thiếu Thông Tin", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. Validate và Chuyển đổi Kiểu dữ liệu (Giữ nguyên)
        
        BigDecimal salary;
        try {
            salary = new BigDecimal(salaryString);
            if (salary.compareTo(BigDecimal.ZERO) <= 0) {
                 JOptionPane.showMessageDialog(view, "Lương phải là một giá trị số dương.", "Lỗi Định Dạng", JOptionPane.WARNING_MESSAGE);
                 return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Lương không hợp lệ. Phải là một giá trị số.", "Lỗi Định Dạng", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Date dob;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate localDate = LocalDate.parse(dobString, formatter); 
            dob = Date.valueOf(localDate); 
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(view, "Ngày sinh (DoB) không đúng định dạng. Vui lòng nhập theo format YYYY-MM-DD.", "Lỗi Định Dạng", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 4. Tạo đối tượng Employee (Giữ nguyên)
        Employee newEmployee = new Employee(
            idNumber, name, address, gender, dob, position, deptName, salary
        );

        // 5. GỌI MODEL ĐỂ LƯU DỮ LIỆU
        // SỬA ĐỔI (5): Sử dụng 'employeeDAO'
        boolean success = employeeDAO.addEmployee(newEmployee);

        // 6. Phản hồi người dùng
        if (success) {
            JOptionPane.showMessageDialog(view, "Thêm nhân viên thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            view.clearForm();

            // =======================================================
            // THÊM MỚI (6): LOGIC TỰ ĐỘNG CẬP NHẬT HEAD DOCTOR
            // =======================================================
            if (position.equals("Head Doctor")) {
                // Gọi DAO để cập nhật bảng Department
                boolean updateDeptSuccess = departmentDAO.updateHeadDoctor(deptName, idNumber, name);
                
                if (updateDeptSuccess) {
                    // Tải lại bảng Department View để thấy thay đổi ngay lập tức
                    departmentController.loadData();
                    System.out.println("LOG: Đã tự động cập nhật Trưởng khoa cho phòng: " + deptName);
                } else {
                    System.err.println("LOG_ERROR: Thêm Employee thành công, nhưng cập nhật Head Doctor thất bại.");
                }
            }
            // =======================================================

        } else {
            JOptionPane.showMessageDialog(view, "Thêm nhân viên thất bại. ID nhân viên có thể đã tồn tại hoặc lỗi kết nối.", "Lỗi Lưu Dữ Liệu", JOptionPane.ERROR_MESSAGE);
        }
    }
}