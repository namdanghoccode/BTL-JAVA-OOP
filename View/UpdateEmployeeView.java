package Java_project.View;

import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.Date;

// Kế thừa từ BaseEmployeeForm
public class UpdateEmployeeView extends BaseEmployeeForm {

    public UpdateEmployeeView() {
        // 1. Truyền Tiêu đề và Tên nút vào constructor lớp cha
        super("UPDATE EMPLOYEE INFORMATION", "Update Employee");

        // 2. Cấu hình riêng: ID không được sửa (Giống Room ID)
        idNumberField.setEditable(false);
        idNumberField.setBackground(new Color(0xE0E0E0)); // Màu xám

        // 3. [QUAN TRỌNG] Vô hiệu hóa Username và Password
        // Lý do: Khi update hồ sơ, không nên cho sửa tài khoản tại đây để bảo mật.

        usernameField.setEditable(false);
        usernameField.setBackground(new Color(0xE0E0E0));
        usernameField.setText("(Cannot change)"); // Dòng chữ nhắc nhở

        passwordField.setEditable(false);
        passwordField.setBackground(new Color(0xE0E0E0));
        passwordField.setText("********"); // Ẩn mật khẩu bằng ký tự sao
    }

    // Tương thích với Controller cũ
    public JButton getUpdateButton() {
        return super.getActionButton();
    }

    public void setDepartmentList(List<String> departments) {
        deptNameComboBox.removeAllItems();
        if (departments != null) {
            for (String dept : departments) {
                deptNameComboBox.addItem(dept);
            }
        }
    }

    /**
     * Đổ dữ liệu nhân viên vào form
     * Lưu ý: Không cần set Username/Password vì chúng ta đã ẩn/khóa ở trên.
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