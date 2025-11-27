package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.sql.Date;

public class UpdatePersonalInfoView extends JPanel {

    // Components
    private JTextField usernameField;
    private JPasswordField passwordField; // Dùng JPasswordField cho mật khẩu
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField dobField;
    private JTextField phoneField;

    private JButton saveButton;
    private JButton cancelButton;

    // Styling
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private final Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Color panelBgColor = Color.WHITE;
    private final Color btnSaveColor = new Color(0x2ECC71); // Màu xanh lá
    private final Color btnCancelColor = new Color(0xE74C3C); // Màu đỏ

    public UpdatePersonalInfoView() {
        initComponents();
        styleComponents();
        layoutComponents();
    }

    private void initComponents() {
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        firstNameField = new JTextField(20);
        lastNameField = new JTextField(20);
        dobField = new JTextField(20); // Định dạng YYYY-MM-DD
        phoneField = new JTextField(20);

        saveButton = new JButton("Save Changes");
        cancelButton = new JButton("Cancel");
    }

    private void styleComponents() {
        setLayout(new GridBagLayout());
        setBackground(panelBgColor);

        Border padding = BorderFactory.createEmptyBorder(20, 20, 20, 20);
        Border titleBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " Update Personal Info ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16)
        );
        setBorder(BorderFactory.createCompoundBorder(padding, titleBorder));

        // Style Buttons
        saveButton.setBackground(btnSaveColor);
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(labelFont);

        cancelButton.setBackground(btnCancelColor);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(labelFont);

        // Style Fields
        setFontForField(usernameField);
        setFontForField(passwordField);
        setFontForField(firstNameField);
        setFontForField(lastNameField);
        setFontForField(dobField);
        setFontForField(phoneField);

        // Username thường không cho sửa (tùy logic của bạn, ở đây tôi để enable nhưng bạn có thể setEditable(false))
        // usernameField.setEditable(false);
    }

    private void setFontForField(JTextField field) {
        field.setFont(fieldFont);
        field.setBorder(BorderFactory.createCompoundBorder(
                field.getBorder(),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
    }

    private void layoutComponents() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addLabelAndField("Username:", usernameField, 0, gbc);
        addLabelAndField("Password:", passwordField, 1, gbc);
        addLabelAndField("First Name:", firstNameField, 2, gbc);
        addLabelAndField("Last Name:", lastNameField, 3, gbc);
        addLabelAndField("Date of Birth (YYYY-MM-DD):", dobField, 4, gbc);
        addLabelAndField("Phone Number:", phoneField, 5, gbc);

        // Button Panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        btnPanel.setBackground(panelBgColor);
        btnPanel.add(saveButton);
        btnPanel.add(cancelButton);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(btnPanel, gbc);
    }

    private void addLabelAndField(String labelText, Component field, int row, GridBagConstraints gbc) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.weightx = 0.3;
        JLabel label = new JLabel(labelText);
        label.setFont(labelFont);
        add(label, gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 0.7;
        add(field, gbc);
    }

    // --- Getters để Controller lấy dữ liệu ---
    public String getUsername() { return usernameField.getText(); }
    public String getPassword() { return new String(passwordField.getPassword()); }
    public String getFirstName() { return firstNameField.getText(); }
    public String getLastName() { return lastNameField.getText(); }
    public String getDob() { return dobField.getText(); }
    public String getPhone() { return phoneField.getText(); }

    public JButton getSaveButton() { return saveButton; }
    public JButton getCancelButton() { return cancelButton; }

    // --- Setter để điền dữ liệu cũ vào form ---
    public void setPatientData(String username, String password, String fName, String lName, Date dob, String phone) {
        usernameField.setText(username);
        passwordField.setText(password);
        firstNameField.setText(fName);
        lastNameField.setText(lName);
        dobField.setText(dob != null ? dob.toString() : "");
        phoneField.setText(phone);
    }
}