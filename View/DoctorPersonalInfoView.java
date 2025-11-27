package Java_project.View;

import Java_project.Pattern.Employee;
import javax.swing.*;
import java.awt.*;

public class DoctorPersonalInfoView extends BaseEmployeeForm {

    public DoctorPersonalInfoView() {
        // 1. Gọi lớp cha: Tiêu đề là "MY PERSONAL INFORMATION", Nút bấm để trống (vì không dùng)
        super("MY PERSONAL INFORMATION", "");

        // 2. Ẩn nút hành động (Save/Add) vì ở đây chỉ xem
        if (actionButton != null) {
            actionButton.setVisible(false);
        }

        // 3. Ẩn thông tin tài khoản (Username/Password) cho gọn
        hideAccountInfo();

        // 4. Khóa tất cả các ô nhập liệu (Chế độ Read-only)
        makeFieldsReadOnly();
    }

    /**
     * Hàm tìm và ẩn các trường Username/Password (bao gồm cả Nhãn và Ô nhập)
     */
    private void hideAccountInfo() {
        // Bước 1: Ẩn 2 ô nhập liệu
        if (usernameField != null) usernameField.setVisible(false);
        if (passwordField != null) passwordField.setVisible(false);

        // Bước 2: Tìm và ẩn các Label "Username:" và "Password:" đi kèm
        // (Chúng nằm cùng panel với usernameField)
        if (usernameField != null && usernameField.getParent() != null) {
            Container formPanel = usernameField.getParent();

            for (Component c : formPanel.getComponents()) {
                if (c instanceof JLabel) {
                    JLabel label = (JLabel) c;
                    String text = label.getText();
                    // Nếu label là Username hoặc Password thì ẩn đi
                    if ("Username:".equals(text) || "Password:".equals(text)) {
                        label.setVisible(false);
                    }
                }
            }
        }
    }

    /**
     * Hàm khóa các ô nhập liệu để người dùng không sửa được
     */
    private void makeFieldsReadOnly() {
        // Danh sách các ô cần khóa
        JTextField[] fields = {
                idNumberField, nameField, dobField, addressField,
                positionField, salaryField
        };

        // Duyệt qua và khóa lại
        for (JTextField field : fields) {
            if (field != null) {
                field.setEditable(false); // Không cho sửa
                field.setBackground(new Color(0xF2F2F2)); // Màu nền xám nhạt
                field.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY)); // Viền mỏng
            }
        }

        // Khóa các thành phần chọn
        if (deptNameComboBox != null) deptNameComboBox.setEnabled(false);
        if (maleRadio != null) maleRadio.setEnabled(false);
        if (femaleRadio != null) femaleRadio.setEnabled(false);
    }

    /**
     * Hàm đổ dữ liệu nhân viên vào form để hiển thị
     */
    public void setEmployeeData(Employee emp) {
        if (emp == null) return;

        idNumberField.setText(emp.getId());
        nameField.setText(emp.getName());
        dobField.setText(emp.getDob() != null ? emp.getDob().toString() : "");
        addressField.setText(emp.getAddress());
        positionField.setText(emp.getPosition());

        // Hiển thị lương (chuyển BigDecimal sang String)
        if (emp.getSalary() != null) {
            salaryField.setText(emp.getSalary().toString());
        } else {
            salaryField.setText("0");
        }

        // Hiển thị giới tính
        if ("Male".equalsIgnoreCase(emp.getGender())) {
            maleRadio.setSelected(true);
        } else {
            femaleRadio.setSelected(true);
        }

        // Hiển thị phòng ban
        deptNameComboBox.removeAllItems();
        if (emp.getDeptName() != null) {
            deptNameComboBox.addItem(emp.getDeptName());
            deptNameComboBox.setSelectedItem(emp.getDeptName());
        }
    }
}