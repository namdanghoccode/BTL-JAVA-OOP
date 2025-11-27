package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.sql.Date;

public class PatientPersonalInfoView extends JPanel {

    // Components
    private JTextField usernameField;
    private JTextField passwordField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField dobField;
    private JTextField phoneField;

    // Styling Constants (Đồng bộ với các View khác)
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private final Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Color panelBgColor = Color.WHITE;
    private final Color readOnlyBgColor = new Color(0xF2F2F2); // Màu xám nhạt cho ô chỉ đọc
    // Kích thước panel con (tùy chọn, để căn giữa đẹp hơn)
    private final Dimension contentPanelSize = new Dimension(600, 400);

    public PatientPersonalInfoView() {
        initComponents();
        styleComponents();
        layoutComponents();
    }

    private void initComponents() {
        usernameField = createReadOnlyField();
        passwordField = createReadOnlyField();
        firstNameField = createReadOnlyField();
        lastNameField = createReadOnlyField();
        dobField = createReadOnlyField();
        phoneField = createReadOnlyField();
    }

    // Hàm helper tạo TextField chỉ đọc
    private JTextField createReadOnlyField() {
        JTextField field = new JTextField(20);
        field.setEditable(false); // Không cho sửa
        field.setBackground(readOnlyBgColor);
        field.setFont(fieldFont);
        field.setBorder(BorderFactory.createCompoundBorder(
                field.getBorder(),
                BorderFactory.createEmptyBorder(5, 5, 5, 5) // Padding trong text field
        ));
        return field;
    }

    private void styleComponents() {
        // Thiết lập cho Panel chính (PersonalInfoView)
        setLayout(new GridBagLayout());
        setBackground(panelBgColor);

        // Tạo border bao quanh
        Border padding = BorderFactory.createEmptyBorder(20, 20, 20, 20);
        Border titleBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " Personal Information ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16)
        );
        setBorder(BorderFactory.createCompoundBorder(padding, titleBorder));
    }

    private void layoutComponents() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Khoảng cách giữa các dòng
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Hàng 0: Username
        addLabelAndField("Username:", usernameField, 0, gbc);

        // Hàng 1: Password
        addLabelAndField("Password:", passwordField, 1, gbc);

        // Hàng 2: First Name
        addLabelAndField("First Name:", firstNameField, 2, gbc);

        // Hàng 3: Last Name
        addLabelAndField("Last Name:", lastNameField, 3, gbc);

        // Hàng 4: Date of Birth
        addLabelAndField("Date of Birth:", dobField, 4, gbc);

        // Hàng 5: Phone Number
        addLabelAndField("Phone Number:", phoneField, 5, gbc);
    }

    // Hàm helper để thêm nhãn và trường vào layout
    private void addLabelAndField(String labelText, JTextField field, int row, GridBagConstraints gbc) {
        gbc.gridy = row;

        // Cột 0: Nhãn
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.weightx = 0.3; // Chiếm 30% chiều ngang
        JLabel label = new JLabel(labelText);
        label.setFont(labelFont);
        add(label, gbc);

        // Cột 1: Trường nhập liệu
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 0.7; // Chiếm 70% chiều ngang
        add(field, gbc);
    }

    /**
     * Phương thức để Controller gọi và đổ dữ liệu vào View
     */
    public void setPatientData(String username, String password, String fName, String lName, Date dob, String phone) {
        usernameField.setText(username);
        passwordField.setText(password);
        firstNameField.setText(fName);
        lastNameField.setText(lName);
        dobField.setText(dob != null ? dob.toString() : "");
        phoneField.setText(phone);
    }
}