package Java_project.Controller;

import Java_project.View.AddEmployeeView;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.DepartmentDAO;
import Java_project.Pattern.Employee;

import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.math.BigDecimal;
import java.sql.Date;

public class AddEmployeeController {

    private final AddEmployeeView view;
    private final EmployeeDAO employeeDAO;
    private final DepartmentDAO departmentDAO;
    private final DepartmentController departmentController;

    public AddEmployeeController(AddEmployeeView view, EmployeeDAO employeeDAO, DepartmentDAO departmentDAO, DepartmentController departmentController) {
        this.view = view;
        this.employeeDAO = employeeDAO;
        this.departmentDAO = departmentDAO;
        this.departmentController = departmentController;

        initListeners();

        // Gọi hàm reload luôn để nạp dữ liệu ban đầu
        reloadDepartmentList();
    }

    private void initListeners() {
        this.view.getAddButton().addActionListener(e -> handleAddEmployee());
    }

    // --- HÀM SỬA LỖI ---
    // Gom logic load và reload vào làm một, sử dụng departmentDAO
    public void reloadDepartmentList() {
        // 1. Lấy danh sách mới từ DAO
        List<String> departments = departmentDAO.getAllDepartmentNames();

        if (departments != null) {
            // 2. Dùng hàm setter có sẵn của View (Thay vì getDepartmentComboBox)
            view.setDepartmentList(departments);

            System.out.println("DEBUG: Đã tải lại danh sách khoa thông qua setDepartmentList");
        } else {
            // Xử lý lỗi nếu cần
            System.err.println("Lỗi: Danh sách phòng ban bị null");
        }
    }

    // (Hàm handleAddEmployee giữ nguyên như file bạn gửi)
    private void handleAddEmployee() {
        String idNumber = view.getIdNumberField().getText().trim();
        String name = view.getNameField().getText().trim();
        String address = view.getAddressField().getText().trim();
        String gender = view.getSelectedGender();
        String dobString = view.getDobField().getText().trim();
        String position = view.getPositionField().getText().trim();
        String deptName = view.getSelectedDepartment();
        String salaryString = view.getSalaryField().getText().trim();

        if (idNumber.isEmpty() || name.isEmpty() || address.isEmpty() ||
                dobString.isEmpty() || position.isEmpty() || salaryString.isEmpty() ||
                gender == null || deptName == null) {
            JOptionPane.showMessageDialog(view, "Vui lòng điền đầy đủ tất cả các trường.", "Lỗi Thiếu Thông Tin", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            BigDecimal salary = new BigDecimal(salaryString);
            if (salary.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(view, "Lương phải dương.", "Lỗi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Date dob = Date.valueOf(LocalDate.parse(dobString, DateTimeFormatter.ofPattern("yyyy-MM-dd")));

            Employee newEmployee = new Employee(idNumber, name, address, gender, dob, position, deptName, salary);

            boolean success = employeeDAO.addEmployee(newEmployee);

            if (success) {
                JOptionPane.showMessageDialog(view, "Thêm nhân viên thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                view.clearForm();

                // Logic cập nhật Head Doctor
                if (position.equalsIgnoreCase("Head Doctor")) {
                    boolean updateDeptSuccess = departmentDAO.updateHeadDoctor(deptName, idNumber, name);
                    if (updateDeptSuccess) {
                        departmentController.loadData();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(view, "Thêm thất bại (ID trùng hoặc lỗi DB).", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Lỗi dữ liệu: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}