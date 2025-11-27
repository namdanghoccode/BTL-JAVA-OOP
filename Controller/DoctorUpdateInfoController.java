package Java_project.Controller;

import Java_project.Pattern.Employee;
import Java_project.Model.EmployeeDAO;
import Java_project.View.DoctorUpdateInfoView;

import javax.swing.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DoctorUpdateInfoController {

    private final DoctorUpdateInfoView view;
    private final EmployeeDAO dao;

    public DoctorUpdateInfoController(DoctorUpdateInfoView view, EmployeeDAO dao) {
        this.view = view;
        this.dao = dao;

        // Gắn sự kiện cho nút "Save Changes"
        this.view.getSaveButton().addActionListener(e -> handleUpdate());
    }

    private void handleUpdate() {
        try {
            // 1. Lấy dữ liệu từ View
            // (Các trường bị khóa như ID, Salary, Position vẫn lấy được text để làm căn cứ, nhưng không sửa được)
            String id = view.getIdNumberField().getText().trim();
            String name = view.getNameField().getText().trim();
            String address = view.getAddressField().getText().trim();
            String gender = view.getSelectedGender();
            String dobString = view.getDobField().getText().trim();

            // Lấy mật khẩu mới
            String newPass = view.getNewPassword().trim();

            // 2. Validate (Kiểm tra dữ liệu)
            if (name.isEmpty() || address.isEmpty() || dobString.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Vui lòng không để trống thông tin cá nhân!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (newPass.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Mật khẩu không được để trống! Hãy nhập mật khẩu mới hoặc nhập lại mật khẩu cũ.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 3. Chuyển đổi định dạng ngày tháng
            Date dob;
            try {
                // Chấp nhận định dạng yyyy-MM-dd
                LocalDate localDate = LocalDate.parse(dobString, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                dob = Date.valueOf(localDate);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(view, "Ngày sinh sai định dạng (yyyy-MM-dd)!", "Lỗi định dạng", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 4. Tạo đối tượng Employee để cập nhật
            // Lưu ý: Các trường null (Position, Dept, Salary, Username) là những trường ta KHÔNG sửa ở đây
            // ID được dùng làm điều kiện WHERE trong SQL
            Employee empToUpdate = new Employee(
                    id,         // ID (để tìm bản ghi)
                    name,       // Tên mới
                    address,    // Địa chỉ mới
                    gender,     // Giới tính mới
                    dob,        // Ngày sinh mới
                    null,       // Position (Giữ nguyên - Doctor ko đc sửa)
                    null,       // Dept (Giữ nguyên)
                    null,       // Salary (Giữ nguyên)
                    null,       // Username (Giữ nguyên)
                    newPass     // Password (CẬP NHẬT MỚI)
            );

            // 5. Gọi DAO thực hiện Transaction cập nhật
            boolean success = dao.updateEmployeeWithPassword(empToUpdate);

            // 6. Thông báo kết quả
            if (success) {
                JOptionPane.showMessageDialog(view, "Cập nhật thông tin & Mật khẩu thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(view, "Cập nhật thất bại. Vui lòng thử lại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(view, "Lỗi hệ thống: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}