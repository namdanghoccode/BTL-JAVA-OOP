package Java_project.View;

import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.Date;

// Kế thừa từ BaseEmployeeView (hoặc BaseEmployeeForm tùy tên bạn đặt ở bài trước)
public class UpdateEmployeeView extends BaseEmployeeForm {

    public UpdateEmployeeView() {
        // Truyền Tiêu đề và Tên nút vào constructor lớp cha
        super("UPDATE EMPLOYEE INFORMATION", "Update Employee");

        // Cấu hình riêng: ID không được sửa (Giống Room ID)
        idNumberField.setEditable(false);
        idNumberField.setBackground(new Color(0xE0E0E0));
    }

    // Tương thích với Controller cũ nếu cần
    public JButton getUpdateButton() {
        return super.getActionButton();
    }

    public void setDepartmentList(List<String> departments) {
        // 'deptNameComboBox' được kế thừa từ BaseEmployeeForm (protected)
        deptNameComboBox.removeAllItems();

        for (String dept : departments) {
            deptNameComboBox.addItem(dept);
        }
    }

    /**
     * PHƯƠNG THỨC MỚI: Đổ dữ liệu với tham số cụ thể (Giống UpdateRoomView)
     * Không dùng Map nữa để đảm bảo an toàn kiểu dữ liệu.
     */
    public void setEmployeeData(String id, String name, String dob, String gender,
                                String address, String position, String deptName, BigDecimal salary) {

        idNumberField.setText(id);
        nameField.setText(name);
        dobField.setText(dob); // Giả sử dob truyền vào là String (YYYY-MM-DD)
        addressField.setText(address);
        positionField.setText(position);

        if (salary != null) {
            salaryField.setText(salary.toString());
        } else {
            salaryField.setText("0");
        }

        // Xử lý Radio Button
        if ("Male".equalsIgnoreCase(gender)) {
            maleRadio.setSelected(true);
        } else if ("Female".equalsIgnoreCase(gender)) {
            femaleRadio.setSelected(true);
        }

        // Xử lý ComboBox Phòng ban
        if (deptName != null) {
            deptNameComboBox.setSelectedItem(deptName);
        }
    }
}