package Java_project.Controller;

import Java_project.View.UpdateEmployeeView;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.DepartmentDAO;
import Java_project.Pattern.Employee;

import javax.swing.JOptionPane;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

public class UpdateEmployeeController {

    private final UpdateEmployeeView view;
    private final EmployeeDAO employeeDAO;
    private final DepartmentDAO departmentDAO;
    private final DepartmentController departmentController; // Để refresh list nếu cần

    public UpdateEmployeeController(UpdateEmployeeView view, EmployeeDAO employeeDAO, DepartmentDAO departmentDAO, DepartmentController departmentController) {
        this.view = view;
        this.employeeDAO = employeeDAO;
        this.departmentDAO = departmentDAO;
        this.departmentController = departmentController;

        // Load danh sách phòng ban ngay khi khởi tạo (để ComboBox có dữ liệu)
        loadDepartmentNames();

        initListeners();
    }

    private void initListeners() {
        // Nút Update (Save)
        this.view.getUpdateButton().addActionListener(e -> handleUpdateEmployee());

        // Nếu bạn có nút Cancel giống Room, thêm listener ở đây:
        // this.view.getCancelButton().addActionListener(e -> resetForm());
    }

    public void loadDepartmentNames() {
        List<String> departments = employeeDAO.getAllDepartmentNames();
        if (departments != null) {
            view.setDepartmentList(departments);
        }
    }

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

    /**
     * Xử lý lưu cập nhật (Tương đương saveUpdatedRoom bên Room)
     */
    private void handleUpdateEmployee() {
        try {
            // 1. Thu thập dữ liệu từ View
            String idNumber = view.getIdNumberField().getText().trim();
            String name = view.getNameField().getText().trim();
            String address = view.getAddressField().getText().trim();
            String gender = view.getSelectedGender();
            String dobString = view.getDobField().getText().trim();
            String position = view.getPositionField().getText().trim();
            String deptName = view.getSelectedDepartment();
            String salaryString = view.getSalaryField().getText().trim();

            // 2. Validate cơ bản
            if (idNumber.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(view, "ID và Tên không được để trống.", "Lỗi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 3. Convert dữ liệu
            BigDecimal salary = new BigDecimal(salaryString);
            LocalDate localDate = LocalDate.parse(dobString, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            Date dob = Date.valueOf(localDate);

            // 4. Tạo đối tượng Employee
            Employee updatedEmployee = new Employee(
                    idNumber, name, address, gender, dob, position, deptName, salary
            );

            // 5. Gọi DAO cập nhật
            boolean success = employeeDAO.updateEmployee(updatedEmployee);

            // 6. Phản hồi
            if (success) {
                JOptionPane.showMessageDialog(view, "Cập nhật thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);

                // Logic phụ: Cập nhật Head Doctor nếu cần
                if ("Head Doctor".equalsIgnoreCase(position)) {
                    departmentDAO.updateHeadDoctor(deptName, idNumber, name);
                    departmentController.loadData(); // Refresh bảng Department
                }

                // Có thể gọi employeeController.loadData() nếu muốn refresh bảng nhân viên chính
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

    // Hàm reset form nếu cần (giống Room)
    private void resetForm() {
        view.clearForm();
    }
}