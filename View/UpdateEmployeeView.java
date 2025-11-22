// hospital_management/View/UpdateEmployeeView.java

package hospital_management.View;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.border.Border; 
import javax.swing.border.MatteBorder; 
import java.awt.*;
import java.util.List;
import java.util.Map; // Cần để nhận dữ liệu từ Model

public class UpdateEmployeeView extends JPanel {

    // --- Các trường nhập liệu (Inputs) ---
    private JTextField idNumberField; // Read-Only
    private JTextField nameField;
    private JTextField dobField;
    private JTextField addressField;
    private JTextField positionField;
    private JTextField salaryField; 
    private JComboBox<String> deptNameComboBox; 

    // --- Lựa chọn Giới tính (Gender) ---
    private ButtonGroup genderGroup;
    private JRadioButton maleRadio;
    private JRadioButton femaleRadio;

    // --- Nút hành động ---
    private JButton updateButton; // Đổi tên nút

    // --- Style Constants ---
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 14);
    private static final Font INPUT_FONT = new Font("Arial", Font.PLAIN, 14); 
    private static final Color PANEL_BACKGROUND = Color.WHITE; 
    
    private static final Border FINAL_INPUT_BORDER = BorderFactory.createCompoundBorder(
        new MatteBorder(1, 1, 1, 1, Color.BLACK), 
        BorderFactory.createEmptyBorder(5, 5, 5, 5) 
    );
    
    public UpdateEmployeeView() {
        // 1. Cấu hình panel chính
        setLayout(new GridBagLayout());
        setBackground(PANEL_BACKGROUND); 
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents(); 
        
        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.anchor = GridBagConstraints.CENTER;
        add(createFormPanel(), gbcMain);
    }

    private void initComponents() {
        // Khởi tạo các đối tượng nhập liệu
        idNumberField = new JTextField(30);
        nameField = new JTextField(30);
        dobField = new JTextField(30);
        addressField = new JTextField(30);
        positionField = new JTextField(30);
        salaryField = new JTextField(30);
        
        deptNameComboBox = new JComboBox<>(); 
        
        // Cài đặt ID là Read-Only
        idNumberField.setEditable(false);
        idNumberField.setBackground(new Color(0xE0E0E0)); // Màu nền xám để phân biệt
        
        // Khởi tạo Gender Radio Buttons
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        maleRadio.setSelected(true); 

        // Khởi tạo nút
        updateButton = new JButton("Update Employee"); // Đổi tên nút
        
        applyStyleToTextFields();
        
        // Áp dụng style cho JComboBox
        deptNameComboBox.setFont(INPUT_FONT);
        deptNameComboBox.setBorder(FINAL_INPUT_BORDER);
        
        applyStyleToRadioAndButton();
    }
    
    private void applyStyleToTextFields() {
        // Áp dụng style cho tất cả text fields 
        JTextField[] fields = {idNumberField, nameField, dobField, addressField, positionField, salaryField}; 
        for (JTextField field : fields) {
            field.setFont(INPUT_FONT);
            field.setBorder(FINAL_INPUT_BORDER);
        }
    }
    
    private void applyStyleToRadioAndButton() {
        maleRadio.setFont(LABEL_FONT);
        maleRadio.setBackground(Color.WHITE); 
        femaleRadio.setFont(LABEL_FONT);
        femaleRadio.setBackground(Color.WHITE);
        
        updateButton.setFont(LABEL_FONT);
        updateButton.setBackground(new Color(0xF0D9A0)); 
        updateButton.setForeground(Color.BLACK);
        updateButton.setOpaque(true);
        updateButton.setBorderPainted(false);
        updateButton.setPreferredSize(new Dimension(200, 40));
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE); 
        
        // Đổi tiêu đề form
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2), 
            "UPDATE EMPLOYEE INFORMATION", // TIÊU ĐỀ MỚI
            TitledBorder.CENTER, 
            TitledBorder.TOP, 
            new Font("Arial", Font.BOLD, 18), 
            Color.BLACK
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 20, 12, 20); 
        gbc.weightx = 1.0; 

        int row = 0;

        // Thêm các hàng nhập liệu
        row = addInputRow(panel, gbc, row, "ID Number:", idNumberField); 
        row = addInputRow(panel, gbc, row, "Name:", nameField); 
        row = addInputRow(panel, gbc, row, "Date of Birth (YYYY-MM-DD):", dobField);
        row = addGenderRow(panel, gbc, row, "Gender:");
        row = addInputRow(panel, gbc, row, "Address:", addressField);
        row = addInputRow(panel, gbc, row, "Position:", positionField);
        row = addComboBoxRow(panel, gbc, row, "Department Name:", deptNameComboBox);
        row = addInputRow(panel, gbc, row, "Salary:", salaryField); 

        // Thêm nút Update Employee
        gbc.gridy = row++; 
        gbc.gridx = 0;
        gbc.gridwidth = 2; 
        gbc.insets = new Insets(20, 20, 10, 20); 
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 0; 
        
        panel.add(updateButton, gbc);

        return panel;
    }
    
    // Phương thức helper để thêm một hàng label và text field
    private int addInputRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JTextField textField) {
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
        panel.add(textField, gbc);

        return row + 1;
    }
    
    // Phương thức helper để thêm hàng cho JComboBox
    private int addComboBoxRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JComboBox<String> comboBox) {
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
        panel.add(comboBox, gbc);

        return row + 1;
    }

    // Phương thức helper để thêm hàng Giới tính
    private int addGenderRow(JPanel panel, GridBagConstraints gbc, int row, String labelText) {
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

    // --- Getters cho Controller ---

    public JTextField getIdNumberField() { return idNumberField; }
    public JTextField getNameField() { return nameField; }
    public JTextField getDobField() { return dobField; } 
    public JTextField getAddressField() { return addressField; }
    public JTextField getPositionField() { return positionField; }
    public JTextField getSalaryField() { return salaryField; } 
    public JComboBox<String> getDeptNameComboBox() { return deptNameComboBox; }
    public JButton getUpdateButton() { return updateButton; } // Getter cho nút mới

    // =======================================================
    // == SỬA LỖI: THÊM 2 GETTERS CÒN THIẾU DƯỚI ĐÂY ==
    // =======================================================
    
    public JRadioButton getMaleRadio() {
        return maleRadio;
    }
    
    public JRadioButton getFemaleRadio() {
        return femaleRadio;
    }
    
    // =======================================================
    
    public String getSelectedDepartment() {
        Object selected = deptNameComboBox.getSelectedItem();
        return (selected != null) ? selected.toString() : null;
    }
    
    // --- PHƯƠNG THỨC MỚI: ĐỔ DỮ LIỆU TỪ MODEL VÀO FORM ---
    public void setEmployeeData(Map<String, Object> data) {
        if (data == null) return;
        
        idNumberField.setText((String) data.get("ID_Number"));
        nameField.setText((String) data.get("Name"));
        addressField.setText((String) data.get("Address"));
        positionField.setText((String) data.get("Position"));
        salaryField.setText(data.get("Salary").toString());
        
        // Format ngày tháng (Date) thành String YYYY-MM-DD
        java.sql.Date dob = (java.sql.Date) data.get("DoB");
        if (dob != null) {
            dobField.setText(dob.toString());
        } else {
            dobField.setText("");
        }
        
        // Thiết lập giới tính
        String gender = (String) data.get("Gender");
        if ("Male".equals(gender)) {
            maleRadio.setSelected(true);
        } else if ("Female".equals(gender)) {
            femaleRadio.setSelected(true);
        }
        
        // Thiết lập Phòng ban đã chọn
        String deptName = (String) data.get("DeptName");
        if (deptName != null) {
            deptNameComboBox.setSelectedItem(deptName);
        } else {
             deptNameComboBox.setSelectedItem(null); // Hoặc mục đầu tiên
        }
    }
    
    // --- Các phương thức hỗ trợ khác ---

    public void setDepartmentList(List<String> departments) {
        deptNameComboBox.removeAllItems();
        if (departments != null) {
            for (String dept : departments) {
                deptNameComboBox.addItem(dept);
            }
        }
    }

    public void clearForm() {
        // ... (Logic clear form) ...
        idNumberField.setText("");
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
        if (maleRadio.isSelected()) {
            return "Male";
        }
        if (femaleRadio.isSelected()) {
            return "Female";
        }
        return null;
    }
}