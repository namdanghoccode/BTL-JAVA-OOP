package Java_project.View;

import javax.swing.*;

public class AddEmployeeView extends BaseEmployeeForm {

    public AddEmployeeView() {
        // Truyền Tiêu đề và Tên nút vào constructor lớp cha
        super("Add New Employee", "Add Employee");
    }

    /**
     * Giữ lại phương thức này để tương thích với AddEmployeeController cũ.
     * Nó trả về actionButton từ lớp cha.
     */
    public JButton getAddButton() {
        return super.getActionButton();
    }

    // Hàm main test nhanh
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Test Add View");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new AddEmployeeView());
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}