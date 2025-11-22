package hospital_management.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class DeleteDepartmentView extends JPanel {

    // 1. Khai báo tất cả components
    private JTextField deptIDField; // Thay thế roomNoField
    private JButton deleteButton;
    private JLabel titleLabel;
    private JPanel contentHolderPanel;

    // 2. Định nghĩa các hằng số styling (Giữ nguyên)
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private final Font componentFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Color buttonColor = new Color(0xD9534F); // Màu đỏ cho nút Delete
    private final Color panelBgColor = Color.WHITE;
    private final Dimension panelSize = new Dimension(800, 500);
    private final Insets componentInsets = new Insets(8, 8, 8, 8);

    /**
     * Constructor
     */
    public DeleteDepartmentView() {
        initComponents();
        styleComponents();
        layoutComponents();
    }

    /**
     * Chỉ khởi tạo các đối tượng
     */
    private void initComponents() {
        titleLabel = new JLabel("Department ID:"); // Thay đổi nhãn
        deptIDField = new JTextField(15);         // Thay đổi tên trường
        deleteButton = new JButton("Delete");

        contentHolderPanel = new JPanel(new GridBagLayout());
    }

    /**
     * Tập trung TOÀN BỘ code về Font, Color, Border.
     */
    private void styleComponents() {
        // 1. Styling cho panel chính (this)
        setBackground(panelBgColor);
        setPreferredSize(panelSize);
        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
        Border titleBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " Delete Department ", // Thay đổi tiêu đề
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                labelFont
        );
        setBorder(BorderFactory.createCompoundBorder(padding, titleBorder));

        // 2. Styling cho panel con
        contentHolderPanel.setBackground(panelBgColor);

        // 3. Styling cho các components
        titleLabel.setFont(labelFont);
        deptIDField.setFont(componentFont);

        deleteButton.setFont(labelFont);
        deleteButton.setBackground(buttonColor);
        deleteButton.setForeground(Color.WHITE);
    }

    /**
     * Tập trung TOÀN BỘ code về Layout.
     */
    private void layoutComponents() {
        // 1. Sắp xếp các component VÀO TRONG panel con
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = componentInsets;

        // Hàng 0: Label (Department ID)
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        contentHolderPanel.add(titleLabel, gbc);

        // Hàng 0: Text Field (DeptID)
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        contentHolderPanel.add(deptIDField, gbc);

        // Hàng 1: Nút Xóa
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        contentHolderPanel.add(deleteButton, gbc);

        // 2. Thêm panel con VÀO panel chính
        setLayout(new GridBagLayout());
        add(contentHolderPanel, new GridBagConstraints());
    }

    // --- Getters cho Controller ---
    public JTextField getDeptIDField() {
        return deptIDField;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public DeleteDepartmentView resetForm() {
        deptIDField.setText("");
        return this;
    }
}