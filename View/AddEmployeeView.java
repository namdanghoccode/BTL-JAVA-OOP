package hospital_management.View;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.border.Border; 
import javax.swing.border.MatteBorder; 
import java.awt.*;
import java.util.List;

public class AddEmployeeView extends JPanel {

    // --- Các trường nhập liệu (Inputs) ---
    private JTextField idNumberField;
    private JTextField nameField;
    private JTextField dobField;
    private JTextField addressField;
    private JTextField positionField;
    private JTextField salaryField; 
    private JComboBox<String> deptNameComboBox; // Đã sửa: JComboBox

    // --- Lựa chọn Giới tính (Gender) ---
    private ButtonGroup genderGroup;
    private JRadioButton maleRadio;
    private JRadioButton femaleRadio;

    // --- Nút hành động ---
    private JButton addButton;

    // --- Style Constants ---
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 14);
    private static final Font INPUT_FONT = new Font("Arial", Font.PLAIN, 14); 
    private static final Color PANEL_BACKGROUND = Color.WHITE; 
    
    private static final Border FINAL_INPUT_BORDER = BorderFactory.createCompoundBorder(
        new MatteBorder(1, 1, 1, 1, Color.BLACK), 
        BorderFactory.createEmptyBorder(5, 5, 5, 5) 
    );
    
    public AddEmployeeView() {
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
        
        deptNameComboBox = new JComboBox<>(); // Khởi tạo JComboBox
        
        // Khởi tạo Gender Radio Buttons
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        maleRadio.setSelected(true); 

        // Khởi tạo nút
        addButton = new JButton("Add Employee");
        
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
        
        addButton.setFont(LABEL_FONT);
        addButton.setBackground(new Color(0xF0D9A0)); 
        addButton.setForeground(Color.BLACK);
        addButton.setOpaque(true);
        addButton.setBorderPainted(false);
        addButton.setPreferredSize(new Dimension(200, 40));
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE); 
        
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2), 
            "Add New Employee", 
            TitledBorder.CENTER, 
            TitledBorder.TOP, 
            new Font("Arial", Font.BOLD, 18), 
            Color.BLACK
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 20, 12, 20); 
        // Đảm bảo Form Panel có thể mở rộng theo chiều ngang
        gbc.weightx = 1.0; 

        int row = 0;

        // Thêm các hàng nhập liệu
        row = addInputRow(panel, gbc, row, "ID Number:", idNumberField); 
        row = addInputRow(panel, gbc, row, "Name:", nameField); 
        row = addInputRow(panel, gbc, row, "Date of Birth (YYYY-MM-DD):", dobField);
        row = addGenderRow(panel, gbc, row, "Gender:");
        row = addInputRow(panel, gbc, row, "Address:", addressField);
        row = addInputRow(panel, gbc, row, "Position:", positionField);
        
        // HÀNG NHẬP LIỆU CHO DEPT NAME MỚI
        row = addComboBoxRow(panel, gbc, row, "Department Name:", deptNameComboBox);
        
        row = addInputRow(panel, gbc, row, "Salary:", salaryField); 

        // Thêm nút Add Employee
        gbc.gridy = row++; 
        gbc.gridx = 0;
        gbc.gridwidth = 2; 
        gbc.insets = new Insets(20, 20, 10, 20); 
        gbc.anchor = GridBagConstraints.CENTER;
        
        // Đặt lại weightx cho nút (để nó không chiếm toàn bộ chiều rộng)
        gbc.weightx = 0; 
        
        panel.add(addButton, gbc);

        return panel;
    }
    
    /**
     * PHƯƠNG THỨC SỬA LỖI CHIỀU RỘNG: Thiết lập fill và weightx rõ ràng
     */
    private int addInputRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JTextField textField) {
        // Label (Cột 0)
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE; 
        gbc.weightx = 0.0; // Label không mở rộng
        panel.add(label, gbc);

        // Text Field (Cột 1)
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL; // Mở rộng chiều ngang
        gbc.weightx = 1.0; // Ưu tiên Text Field mở rộng (Khắc phục lỗi)
        panel.add(textField, gbc);

        return row + 1;
    }
    
    /**
     * PHƯƠNG THỨC SỬA LỖI CHIỀU RỘNG: Thiết lập fill và weightx rõ ràng cho ComboBox
     */
    private int addComboBoxRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, JComboBox<String> comboBox) {
        // Label (Cột 0)
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE; 
        gbc.weightx = 0.0; // Label không mở rộng
        panel.add(label, gbc);

        // ComboBox (Cột 1)
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL; // Mở rộng chiều ngang
        gbc.weightx = 1.0; // Ưu tiên ComboBox mở rộng (Khắc phục lỗi)
        panel.add(comboBox, gbc);

        return row + 1;
    }

    private int addGenderRow(JPanel panel, GridBagConstraints gbc, int row, String labelText) {
        // Đảm bảo gbc.weightx = 0 và gbc.fill = NONE cho label
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.fill = GridBagConstraints.NONE; 
        gbc.weightx = 0.0; 
        panel.add(label, gbc);

        // Đảm bảo gbc.weightx = 1.0 cho panel chứa radio button
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        genderPanel.setBackground(Color.WHITE); 
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.NONE; // Panel radio button không cần mở rộng
        gbc.weightx = 1.0; // Nhưng nó cho phép vùng chứa mở rộng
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
    
    public JComboBox<String> getDeptNameComboBox() { 
        return deptNameComboBox; 
    }
    
    public String getSelectedDepartment() {
        Object selected = deptNameComboBox.getSelectedItem();
        return (selected != null) ? selected.toString() : null;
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

    public JButton getAddButton() { return addButton; }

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
    
    // --- PHƯƠNG THỨC MAIN ĐỂ CHẠY THỬ ĐỘC LẬP (Giữ nguyên) ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { 
            JFrame frame = new JFrame("Test Add Employee View");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            AddEmployeeView addView = new AddEmployeeView();
            
            frame.getContentPane().add(addView);
            
            frame.setSize(850, 750); 
            
            frame.setLocationRelativeTo(null); 
            frame.setVisible(true);
        });
    }
}