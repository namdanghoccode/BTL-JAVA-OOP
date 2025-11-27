package Java_project.Controller;

import Java_project.View.AddEmployeeView;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.DepartmentDAO;
// [QUAN TRỌNG] Phải dùng Entity mới trong Model, không dùng Pattern nữa
import Java_project.Pattern.Employee;

import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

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
        reloadDepartmentList();
    }

    private void initListeners() {
        this.view.getAddButton().addActionListener(e -> handleAddEmployee());
    }

    public void reloadDepartmentList() {
        List<String> departments = departmentDAO.getAllDepartmentNames();
        if (departments != null) {
            view.setDepartmentList(departments);
        } else {
            System.err.println("Lỗi: Danh sách phòng ban bị null");
        }
    }

    private void handleAddEmployee() {
        // 1. Lấy thông tin cơ bản
        String idNumber = view.getIdNumberField().getText().trim();
        String name = view.getNameField().getText().trim();
        String address = view.getAddressField().getText().trim();
        String gender = view.getSelectedGender();
        String dobString = view.getDobField().getText().trim();
        String position = view.getPositionField().getText().trim();
        String deptName = view.getSelectedDepartment();
        String salaryString = view.getSalaryField().getText().trim();

        // 2. [MỚI] Lấy thông tin tài khoản
        String username = view.getUsernameField().getText().trim();
        // PasswordField trả về char[], cần chuyển sang String
        String password = new String(view.getPasswordField().getPassword()).trim();

        // 3. Validate dữ liệu (Thêm check user/pass)
        if (idNumber.isEmpty() || name.isEmpty() || address.isEmpty() ||
                dobString.isEmpty() || position.isEmpty() || salaryString.isEmpty() ||
                username.isEmpty() || password.isEmpty() || // <-- Check thêm ở đây
                gender == null || deptName == null) {

            JOptionPane.showMessageDialog(view, "Vui lòng điền đầy đủ tất cả các trường (bao gồm tài khoản)!", "Lỗi Thiếu Thông Tin", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            BigDecimal salary = new BigDecimal(salaryString);
            if (salary.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(view, "Lương phải dương.", "Lỗi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Date dob = Date.valueOf(LocalDate.parse(dobString, DateTimeFormatter.ofPattern("yyyy-MM-dd")));

            // 4. [MỚI] Tạo đối tượng Employee với đầy đủ 10 tham số (User + Pass)
            Employee newEmployee = new Employee(
                    idNumber, name, address, gender, dob, position, deptName, salary,
                    username, password // <-- Truyền vào đây
            );

            // 5. Gọi DAO (Hàm này đã được sửa để Transaction cả 2 bảng)
            boolean success = employeeDAO.addEmployee(newEmployee);

            if (success) {
                JOptionPane.showMessageDialog(view, "Thêm nhân viên & Tạo tài khoản thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                view.clearForm();

                // Logic cập nhật Head Doctor (giữ nguyên)
                if (position.equalsIgnoreCase("Head Doctor")) {
                    boolean updateDeptSuccess = departmentDAO.updateHeadDoctor(deptName, idNumber, name);
                    if (updateDeptSuccess) {
                        departmentController.loadData();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(view, "Thêm thất bại (Có thể trùng ID hoặc Username).", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(view, "Ngày sinh sai định dạng (yyyy-MM-dd) hoặc lỗi số liệu!", "Lỗi Định Dạng", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi hệ thống: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}