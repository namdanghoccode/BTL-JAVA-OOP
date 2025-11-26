package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;

public abstract class BaseEmployeeForm extends JPanel {

    // --- Các trường nhập liệu ---
    protected JTextField idNumberField;
    // [MỚI] Thêm 2 trường cho tài khoản
    protected JTextField usernameField;
    protected JPasswordField passwordField; // Dùng JPasswordField để ẩn ký tự

    protected JTextField nameField;
    protected JTextField dobField;
    protected JTextField addressField;
    protected JTextField positionField;
    protected JTextField salaryField;
    protected JComboBox<String> deptNameComboBox;

    // --- Lựa chọn Giới tính ---
    protected ButtonGroup genderGroup;
    protected JRadioButton maleRadio;
    protected JRadioButton femaleRadio;

    // --- Nút hành động ---
    protected JButton actionButton;

    // --- Style Constants ---
    protected static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 14);
    protected static final Font INPUT_FONT = new Font("Arial", Font.PLAIN, 14);
    protected static final Color PANEL_BACKGROUND = Color.WHITE;
    protected static final Border FINAL_INPUT_BORDER = BorderFactory.createCompoundBorder(
            new MatteBorder(1, 1, 1, 1, Color.BLACK),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
    );

    // Biến lưu tiêu đề và tên nút
    private String formTitle;
    private String buttonText;

    public BaseEmployeeForm(String formTitle, String buttonText) {
        this.formTitle = formTitle;
        this.buttonText = buttonText;

        setLayout(new GridBagLayout());
        setBackground(PANEL_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();

        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.anchor = GridBagConstraints.CENTER;
        gbcMain.weightx = 1.0;
        gbcMain.fill = GridBagConstraints.HORIZONTAL;
        add(createFormPanel(), gbcMain);
    }

    protected void initComponents() {
        idNumberField = new JTextField(30);

        // [MỚI] Khởi tạo Username và Password
        usernameField = new JTextField(30);
        passwordField = new JPasswordField(30);

        nameField = new JTextField(30);
        dobField = new JTextField(30);
        addressField = new JTextField(30);
        positionField = new JTextField(30);
        salaryField = new JTextField(30);
        deptNameComboBox = new JComboBox<>();

        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        maleRadio.setSelected(true);

        actionButton = new JButton(buttonText);

        applyStyles();
    }

    protected void applyStyles() {
        // [MỚI] Thêm usernameField vào mảng để style
        JTextField[] fields = {idNumberField, usernameField, nameField, dobField, addressField, positionField, salaryField};
        for (JTextField field : fields) {
            field.setFont(INPUT_FONT);
            field.setBorder(FINAL_INPUT_BORDER);
        }

        // [MỚI] Style riêng cho PasswordField
        passwordField.setFont(INPUT_FONT);
        passwordField.setBorder(FINAL_INPUT_BORDER);

        deptNameComboBox.setFont(INPUT_FONT);
        deptNameComboBox.setBorder(FINAL_INPUT_BORDER);

        maleRadio.setFont(LABEL_FONT);
        maleRadio.setBackground(Color.WHITE);
        femaleRadio.setFont(LABEL_FONT);
        femaleRadio.setBackground(Color.WHITE);

        actionButton.setFont(LABEL_FONT);
        actionButton.setBackground(new Color(0xF0D9A0));
        actionButton.setForeground(Color.BLACK);
        actionButton.setOpaque(true);
        actionButton.setBorderPainted(false);
        actionButton.setPreferredSize(new Dimension(200, 40));
    }

    protected JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);

        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2),
                formTitle,
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 18),
                Color.BLACK
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 20, 12, 20);
        gbc.weightx = 1.0;

        int row = 0;
        row = addInputRow(panel, gbc, row, "ID Number:", idNumberField);

        // [MỚI] Thêm 2 hàng nhập liệu vào giao diện
        row = addInputRow(panel, gbc, row, "Username:", usernameField);
        row = addInputRow(panel, gbc, row, "Password:", passwordField);

        row = addInputRow(panel, gbc, row, "Name:", nameField);
        row = addInputRow(panel, gbc, row, "Date of Birth (YYYY-MM-DD):", dobField);
        row = addGenderRow(panel, gbc, row, "Gender:");
        row = addInputRow(panel, gbc, row, "Address:", addressField);
        row = addInputRow(panel, gbc, row, "Position:", positionField);
        row = addComboBoxRow(panel, gbc, row, "Department Name:", deptNameComboBox);
        row = addInputRow(panel, gbc, row, "Salary:", salaryField);

        gbc.gridy = row++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 20, 10, 20);
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 0;
        panel.add(actionButton, gbc);

        return panel;
    }

    // --- Helper Layout Methods ---
    protected int addInputRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JTextField component) {
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(component, gbc);
        return row + 1;
    }

    protected int addComboBoxRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JComboBox<String> component) {
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(component, gbc);
        return row + 1;
    }

    protected int addGenderRow(JPanel panel, GridBagConstraints gbc, int row, String labelText) {
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        panel.add(label, gbc);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        genderPanel.setBackground(Color.WHITE);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 1.0;
        panel.add(genderPanel, gbc);
        return row + 1;
    }

    // --- Common Public Methods ---
    public void setDepartmentList(List<String> departments) {
        deptNameComboBox.removeAllItems();
        if (departments != null) {
            for (String dept : departments) {
                deptNameComboBox.addItem(dept);
            }
        }
    }

    public void clearForm() {
        idNumberField.setText("");
        // [MỚI] Clear cả 2 ô tài khoản
        usernameField.setText("");
        passwordField.setText("");

        nameField.setText("");
        dobField.setText("");
        addressField.setText("");
        positionField.setText("");
        salaryField.setText("");
        maleRadio.setSelected(true);
        if (deptNameComboBox.getItemCount() > 0) {
            deptNameComboBox.setSelectedIndex(0);
        }
    }

    public String getSelectedGender() {
        return maleRadio.isSelected() ? "Male" : "Female";
    }

    public String getSelectedDepartment() {
        Object selected = deptNameComboBox.getSelectedItem();
        return (selected != null) ? selected.toString() : null;
    }

    // --- Getters ---
    public JTextField getIdNumberField() { return idNumberField; }

    // [MỚI] Getter cho 2 ô tài khoản để Controller lấy dữ liệu
    public JTextField getUsernameField() { return usernameField; }
    public JPasswordField getPasswordField() { return passwordField; }

    public JTextField getNameField() { return nameField; }
    public JTextField getDobField() { return dobField; }
    public JTextField getAddressField() { return addressField; }
    public JTextField getPositionField() { return positionField; }
    public JTextField getSalaryField() { return salaryField; }
    public JComboBox<String> getDeptNameComboBox() { return deptNameComboBox; }
    public JRadioButton getMaleRadio() { return maleRadio; }
    public JRadioButton getFemaleRadio() { return femaleRadio; }

    public JButton getActionButton() { return actionButton; }
}