package hospital_management.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public abstract class BaseDepartmentForm extends JPanel {

    // Components (Đã loại bỏ Head Doctor Name và ID)
    protected JTextField deptIDField;
    protected JTextField deptNameField;
    protected JTextField locationField;

    protected JButton saveButton;
    protected JButton cancelButton;

    // Styling Constants (Giữ nguyên)
    protected final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    protected final Font componentFont = new Font("Segoe UI", Font.PLAIN, 14);
    protected final Color saveButtonColor = new Color(0x004D4D);
    protected final Color cancelButtonColor = new Color(0xD32F2F);
    protected final Color disabledBgColor = new Color(0xEEEEEE);
    protected final Color panelBgColor = Color.WHITE;
    protected final Dimension panelSize = new Dimension(800, 500);

    /**
     * Constructor
     */
    public BaseDepartmentForm(String titleText, String saveButtonText) {
        initComponents(saveButtonText);
        styleComponents(titleText);
        layoutComponents();
    }

    /**
     * Khởi tạo các đối tượng (Đã loại bỏ Head Doctor components)
     */
    private void initComponents(String saveButtonText) {
        deptIDField = new JTextField(15);
        deptNameField = new JTextField(15);
        locationField = new JTextField(15); // Chỉ còn 3 trường nhập liệu chính

        saveButton = new JButton(saveButtonText);
        cancelButton = new JButton("Cancel");
    }

    /**
     * Tập trung code styling
     */
    private void styleComponents(String titleText) {
        // 1. Panel chính
        setPreferredSize(panelSize);
        setBackground(panelBgColor);
        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
        Border title = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                titleText,
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                labelFont
        );
        setBorder(BorderFactory.createCompoundBorder(padding, title));

        // 2. Components
        deptIDField.setText("Auto create");
        deptIDField.setEditable(false);
        deptIDField.setFont(componentFont);
        deptIDField.setBackground(disabledBgColor);

        deptNameField.setFont(componentFont);
        locationField.setFont(componentFont); // Đã loại bỏ Head Doctor

        saveButton.setFont(labelFont);
        saveButton.setBackground(saveButtonColor);
        saveButton.setForeground(Color.WHITE);

        cancelButton.setFont(labelFont);
        cancelButton.setBackground(cancelButtonColor);
        cancelButton.setForeground(Color.WHITE);
    }

    /**
     * Tập trung code layout (Đã điều chỉnh lại vị trí)
     */
    private void layoutComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Hàng 0: DeptID
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Department ID:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(deptIDField, gbc);

        // Hàng 1: Dept Name
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Department Name:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(deptNameField, gbc);

        // Hàng 2: Location (Đã di chuyển lên)
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Location:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(locationField, gbc);

        // Hàng 3: Nút bấm (Đã điều chỉnh gridy)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(20, 8, 8, 8);
        add(buttonPanel, gbc);
    }

    // Hàm helper
    private JLabel createLabel(String text, Font font) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        return label;
    }

    // GETTERS (Đã loại bỏ getters của Head Doctor)
    public JTextField getDeptIDField() { return deptIDField; }
    public JTextField getDeptNameField() { return deptNameField; }
    public JTextField getLocationField() { return locationField; }
    public JButton getSaveButton() { return saveButton; }
    public JButton getCancelButton() { return cancelButton; }
}