package Java_project.View;

import Java_project.Objects.Employee;
import javax.swing.*;
import java.awt.*;

public class DoctorUpdateInfoView extends BaseEmployeeForm {

    public DoctorUpdateInfoView() {
        // 1. Gọi lớp cha: Tiêu đề form và Tên nút bấm
        super("UPDATE MY INFORMATION", "Save Changes");

        // 2. Thiết lập trạng thái các trường (Cái nào được sửa, cái nào không)
        configureFields();
    }

    private void configureFields() {
        // --- CÁC TRƯỜNG KHÔNG ĐƯỢC SỬA (READ-ONLY) ---
        // ID và Username là định danh, không thể đổi
        disableField(idNumberField);
        disableField(usernameField);

        // Lương và Chức vụ do Admin quyết định, Doctor không được tự sửa
        disableField(salaryField);
        disableField(positionField);

        // Phòng ban cũng cố định
        deptNameComboBox.setEnabled(false);

        // --- CÁC TRƯỜNG ĐƯỢC PHÉP SỬA ---
        // Mật khẩu: Cho phép nhập mới
        passwordField.setEditable(true);
        passwordField.setBackground(Color.WHITE);
        passwordField.setText(""); // Để trống để người dùng nhập mật khẩu mới

        // Thông tin cá nhân: Cho phép sửa
        nameField.setEditable(true);
        addressField.setEditable(true);
        dobField.setEditable(true);

        // Radio button giới tính: Cho phép chọn
        maleRadio.setEnabled(true);
        femaleRadio.setEnabled(true);
    }

    /**
     * Hàm tiện ích để làm mờ các ô không cho sửa
     */
    private void disableField(JTextField field) {
        field.setEditable(false);
        field.setBackground(new Color(0xE0E0E0)); // Màu xám để báo hiệu
        field.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
    }

    /**
     * Đổ dữ liệu hiện tại của bác sĩ vào Form
     */
    public void setEmployeeData(Employee emp) {
        if (emp == null) return;

        // Điền các thông tin cố định
        idNumberField.setText(emp.getId());
        usernameField.setText(emp.getUsername());

        // Điền các thông tin có thể sửa
        nameField.setText(emp.getName());
        addressField.setText(emp.getAddress());

        // Xử lý ngày sinh (tránh lỗi null)
        if (emp.getDob() != null) {
            dobField.setText(emp.getDob().toString());
        } else {
            dobField.setText("");
        }

        // Điền chức vụ và lương (chỉ để xem)
        positionField.setText(emp.getPosition());
        if (emp.getSalary() != null) {
            salaryField.setText(emp.getSalary().toString());
        }

        // Chọn giới tính
        if ("Male".equalsIgnoreCase(emp.getGender())) {
            maleRadio.setSelected(true);
        } else {
            femaleRadio.setSelected(true);
        }

        // Chọn phòng ban
        deptNameComboBox.removeAllItems();
        if (emp.getDeptName() != null) {
            deptNameComboBox.addItem(emp.getDeptName());
            deptNameComboBox.setSelectedItem(emp.getDeptName());
        }
    }

    /**
     * Getter để Controller bắt sự kiện nút "Save Changes"
     */
    public JButton getSaveButton() {
        return actionButton; // actionButton được kế thừa từ BaseEmployeeForm
    }

    /**
     * Getter lấy mật khẩu mới (Controller sẽ dùng cái này)
     */
    public String getNewPassword() {
        return new String(passwordField.getPassword());
    }
}