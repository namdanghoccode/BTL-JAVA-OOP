package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public abstract class BasePatientForm extends JPanel {

    // Components cho Patient
    protected JTextField patientIdField;
    protected JTextField firstNameField;
    protected JTextField lastNameField;
    protected JTextField dateOfBirthField;
    protected JComboBox<String> genderCombo;
    protected JTextField phoneNumberField;
    protected JTextField roomField; // Đã đổi
    protected JTextField addressField;
    protected JTextField registrationDateField;

    protected JButton saveButton;
    protected JButton cancelButton;

    // Styling Constants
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
    public BasePatientForm(String titleText, String saveButtonText) {
        initComponents(saveButtonText);
        styleComponents(titleText);
        layoutComponents(); // Sẽ gọi hàm đã được sửa
    }

    /**
     * Khởi tạo các đối tượng cho Patient
     */
    private void initComponents(String saveButtonText) {
        patientIdField = new JTextField(20);
        firstNameField = new JTextField(20);
        lastNameField = new JTextField(20);
        dateOfBirthField = new JTextField(20);

        String[] genders = {"Male", "Female", "Other"};
        genderCombo = new JComboBox<>(genders);

        phoneNumberField = new JTextField(20);
        roomField = new JTextField(20); // Đã đổi
        addressField = new JTextField(20);
        registrationDateField = new JTextField(20);

        saveButton = new JButton(saveButtonText);
        cancelButton = new JButton("Cancel");
    }

    /**
     * Styling cho các component của Patient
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
        patientIdField.setText("Auto create");
        patientIdField.setEditable(false);
        patientIdField.setFont(componentFont);
        patientIdField.setBackground(disabledBgColor);

        firstNameField.setFont(componentFont);
        lastNameField.setFont(componentFont);
        dateOfBirthField.setFont(componentFont);
        genderCombo.setFont(componentFont);
        phoneNumberField.setFont(componentFont);
        roomField.setFont(componentFont); // Đã đổi
        addressField.setFont(componentFont);
        registrationDateField.setFont(componentFont);

        // Nút bấm
        saveButton.setFont(labelFont);
        saveButton.setBackground(saveButtonColor);
        saveButton.setForeground(Color.WHITE);

        cancelButton.setFont(labelFont);
        cancelButton.setBackground(cancelButtonColor);
        cancelButton.setForeground(Color.WHITE);
    }

    /**
     * SỬA ĐỔI: Layout cho các component của Patient
     */
    private void layoutComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Cột 0 & 1: Thông tin cơ bản
        gbc.anchor = GridBagConstraints.EAST;
        // Hàng 0: Patient ID
        gbc.gridx = 0; gbc.gridy = 0;
        add(createLabel("Patient ID:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(patientIdField, gbc);

        // Hàng 1: First Name
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("First Name:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(firstNameField, gbc);

        // Hàng 2: Last Name
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Last Name:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(lastNameField, gbc);

        // Hàng 3: Date of Birth
        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Date of Birth:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(dateOfBirthField, gbc);

        // Cột 2 & 3: Thông tin liên lạc và khác
        gbc.anchor = GridBagConstraints.EAST;
        // Hàng 0: Gender
        gbc.gridx = 2; gbc.gridy = 0;
        add(createLabel("Gender:", labelFont), gbc);
        gbc.gridx = 3; gbc.anchor = GridBagConstraints.WEST;
        add(genderCombo, gbc);

        // Hàng 1: Phone Number
        gbc.gridx = 2; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Phone Number:", labelFont), gbc);
        gbc.gridx = 3; gbc.anchor = GridBagConstraints.WEST;
        add(phoneNumberField, gbc);

        // Hàng 2: Room <-- ĐÃ SỬA LỖI
        gbc.gridx = 2; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Room:", labelFont), gbc); // Sửa "Email:" thành "Room:"
        gbc.gridx = 3; gbc.anchor = GridBagConstraints.WEST;
        add(roomField, gbc); // Component đã đúng (roomField)

        // Hàng 3: Address
        gbc.gridx = 2; gbc.gridy = 3; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Address:", labelFont), gbc);
        gbc.gridx = 3; gbc.anchor = GridBagConstraints.WEST;
        add(addressField, gbc);

        // Hàng cuối: Nút bấm
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 4;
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

    // Getters cho các component của Patient
    public JTextField getPatientIdField() { return patientIdField; }
    public JTextField getFirstNameField() { return firstNameField; }
    public JTextField getLastNameField() { return lastNameField; }
    public JTextField getDateOfBirthField() { return dateOfBirthField; }
    public JComboBox<String> getGenderCombo() { return genderCombo; }
    public JTextField getPhoneNumberField() { return phoneNumberField; }
    public JTextField getRoomField() { return roomField; } // Đã đổi
    public JTextField getAddressField() { return addressField; }
    public JTextField getRegistrationDateField() { return registrationDateField; }
    public JButton getSaveButton() { return saveButton; }
    public JButton getCancelButton() { return cancelButton; }
}