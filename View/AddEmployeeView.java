package Java_project.View;

import javax.swing.*;
import java.util.List;

public class AddEmployeeView extends BaseEmployeeForm {
    public AddEmployeeView() {
        // Truyền Tiêu đề và Tên nút vào constructor lớp cha
        super("Add New Employee", "Add Employee");
    }

    public JButton getAddButton() {
        return super.getActionButton();
    }

    public void setDepartmentList(List<String> departments) {
        deptNameComboBox.removeAllItems();

        for (String dept : departments) {
            deptNameComboBox.addItem(dept);
        }
    }
}