package hospital_management.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class FindForUpdateDepartmentView extends JPanel {

    // 1. Components
    private JTextField deptIDField; // Thay đổi từ roomNoField
    private JButton findButton;
    private JLabel titleLabel;
    private JPanel contentHolderPanel;

    // 2. Styling Constants (Giữ nguyên)
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private final Font componentFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Color panelBgColor = Color.WHITE;
    private final Dimension panelSize = new Dimension(800, 500);
    private final Insets componentInsets = new Insets(8, 8, 8, 8);

    /**
     * Constructor
     */
    public FindForUpdateDepartmentView() {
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
        findButton = new JButton("Find");
        contentHolderPanel = new JPanel(new GridBagLayout());
    }

    /**
     * Tập trung code styling (Font, Color, Border)
     */
    private void styleComponents() {
        // 1. Panel chính (this)
        setBackground(panelBgColor);
        setPreferredSize(panelSize);
        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
        Border titleBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " Department need to update ", // Thay đổi tiêu đề
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                labelFont
        );
        setBorder(BorderFactory.createCompoundBorder(padding, titleBorder));

        // 2. Panel con
        contentHolderPanel.setBackground(panelBgColor);

        // 3. Components
        titleLabel.setFont(labelFont);
        deptIDField.setFont(componentFont); // Áp dụng font
        findButton.setFont(labelFont);
    }

    /**
     * Tập trung code layout (add, GridBagConstraints)
     */
    private void layoutComponents() {
        // 1. Thêm components vào panel con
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

        // Hàng 1: Nút Tìm
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        contentHolderPanel.add(findButton, gbc);

        // 2. Thêm panel con vào panel chính (để căn giữa)
        setLayout(new GridBagLayout());
        add(contentHolderPanel, new GridBagConstraints());
    }

    // Getters cho Controller
    public JTextField getDeptIDField() {
        return deptIDField;
    }

    public JButton getFindButton() {
        return findButton;
    }

    public FindForUpdateDepartmentView resetForm() {
        deptIDField.setText("");
        return this;
    }
}