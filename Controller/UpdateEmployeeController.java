package Java_project.Controller;

import Java_project.View.UpdateEmployeeView;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.DepartmentDAO;
import Java_project.Objects.Employee;

import javax.swing.JOptionPane;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

public class UpdateEmployeeController {

    // View chứa form cập nhật nhân viên
    private final UpdateEmployeeView view;
    // DAO tương tác dữ liệu nhân viên
    private final EmployeeDAO employeeDAO;
    // DAO tương tác dữ liệu phòng ban (để lấy danh sách tên phòng ban)
    private final DepartmentDAO departmentDAO;
    // Controller để refresh dữ liệu nếu cần thiết
    private final DepartmentController departmentController;

    public UpdateEmployeeController(UpdateEmployeeView view, EmployeeDAO employeeDAO, DepartmentDAO departmentDAO, DepartmentController departmentController) {
        this.view = view;
        this.employeeDAO = employeeDAO;
        this.departmentDAO = departmentDAO;
        this.departmentController = departmentController;

        loadDepartmentNames();
        initListeners();
    }

    // Gắn sự kiện cho nút cập nhật
    private void initListeners() {
        this.view.getUpdateButton().addActionListener(e -> handleUpdateEmployee());
    }

    // Tải danh sách phòng ban vào combobox
    public void loadDepartmentNames() {
        List<String> departments = employeeDAO.getAllDepartmentNames();
        if (departments != null) {
            view.setDepartmentList(departments);
        }
    }

    // Tải lại danh sách phòng ban (công khai để module khác gọi)
    public void reloadDepartmentList() {
        List<String> departments = departmentDAO.getAllDepartmentNames();
        if (departments != null) {
            view.setDepartmentList(departments);
            System.out.println("DEBUG: Đã tải lại danh sách khoa thông qua setDepartmentList");
        } else {
            System.err.println("Lỗi: Danh sách phòng ban bị null");
        }
    }

    // Xử lý logic cập nhật nhân viên
    private void handleUpdateEmployee() {
        try {
            // Lấy dữ liệu từ các trường nhập liệu
            String idNumber = view.getIdNumberField().getText().trim();
            String name = view.getNameField().getText().trim();
            String address = view.getAddressField().getText().trim();
            String gender = view.getSelectedGender();
            String dobString = view.getDobField().getText().trim();
            String position = view.getPositionField().getText().trim();
            String deptName = view.getSelectedDepartment();
            String salaryString = view.getSalaryField().getText().trim();

            if (idNumber.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(view, "ID và Tên không được để trống.", "Lỗi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            BigDecimal salary = new BigDecimal(salaryString);
            LocalDate localDate = LocalDate.parse(dobString, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            Date dob = Date.valueOf(localDate);

            // Tạo đối tượng Employee mới để update
            Employee updatedEmployee = new Employee(
                    idNumber, name, address, gender, dob, position, deptName, salary, null, null
            );

            boolean success = employeeDAO.updateEmployee(updatedEmployee);

            if (success) {
                JOptionPane.showMessageDialog(view, "Cập nhật thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);

                // Nếu chức vụ là Trưởng khoa thì cập nhật vào bảng Department
                if ("Head Doctor".equalsIgnoreCase(position)) {
                    departmentDAO.updateHeadDoctor(deptName, idNumber, name);
                    departmentController.loadData();
                }
            } else {
                JOptionPane.showMessageDialog(view, "Cập nhật thất bại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Lương phải là số.", "Lỗi Định Dạng", JOptionPane.WARNING_MESSAGE);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(view, "Ngày sinh sai định dạng (YYYY-MM-DD).", "Lỗi Định Dạng", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi hệ thống: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        view.clearForm();
    }
}