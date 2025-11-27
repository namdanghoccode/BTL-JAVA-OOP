//package Java_project.View;
//
//import javax.swing.*;
//import javax.swing.border.EmptyBorder;
//import java.awt.*;
//
//public class AddAppointmentView extends JPanel {
//
//    // 1. Components (Variables kept same to match Database/Controller)
//    private JTextField txtPatientName;
//    private JTextField txtPatientPhone;
//    private JTextField txtDOB;
//    private JTextField txtAge;
//    private JTextField txtSymptoms;
//    private JComboBox<String> cbDoctorName;
//    private JTextField txtAppointmentDate;
//    private JComboBox<String> cbAppointmentTime;
//
//    private JButton btnBook;
//    private JButton btnCancel;
//
//    // Styling
//    private final Color PRIMARY_COLOR = new Color(52, 152, 219);
//    private final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
//    private final Font INPUT_FONT = new Font("Segoe UI", Font.PLAIN, 14);
//
//    public AddAppointmentView() {
//        initComponents();
//        setupLayout();
//    }
//
//    private void initComponents() {
//        // Init Input Fields
//        txtPatientName = new JTextField(20);
//        txtPatientPhone = new JTextField(20);
//
//        txtDOB = new JTextField(20);
//        txtDOB.setToolTipText("Format: YYYY-MM-DD"); // Tooltip is already English
//
//        txtAge = new JTextField(20);
//        txtSymptoms = new JTextField(20);
//
//        // Doctor Dropdown
//        cbDoctorName = new JComboBox<>();
//        cbDoctorName.addItem("-- Select Doctor --"); // English default item
//
//        // Appointment Date
//        txtAppointmentDate = new JTextField(20);
//        txtAppointmentDate.setToolTipText("Format: YYYY-MM-DD");
//
//        // Time Slots
//        String[] timeSlots = {"7AM", "8AM", "9AM", "10AM", "2PM", "3PM", "4PM"};
//        cbAppointmentTime = new JComboBox<>(timeSlots);
//
//        // Buttons
//        btnBook = new JButton("Book Appointment"); // English Label
//        styleButton(btnBook, PRIMARY_COLOR);
//
//        btnCancel = new JButton("Cancel"); // English Label
//        styleButton(btnCancel, Color.GRAY);
//    }
//
//    private void setupLayout() {
//        setLayout(new BorderLayout());
//        setBackground(Color.WHITE);
//
//        // --- HEADER ---
//        JLabel lblTitle = new JLabel("BOOK APPOINTMENT", SwingConstants.CENTER); // English Title
//        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
//        lblTitle.setForeground(PRIMARY_COLOR);
//        lblTitle.setBorder(new EmptyBorder(20, 0, 20, 0));
//        add(lblTitle, BorderLayout.NORTH);
//
//        // --- FORM CONTENT (GridBagLayout) ---
//        JPanel formPanel = new JPanel(new GridBagLayout());
//        formPanel.setBackground(Color.WHITE);
//        formPanel.setBorder(new EmptyBorder(10, 50, 10, 50));
//
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.insets = new Insets(10, 10, 10, 10);
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//
//        int row = 0;
//
//        // Adding Rows (English Labels)
//        addFormRow(formPanel, gbc, "Patient Name:", txtPatientName, row++);
//        addFormRow(formPanel, gbc, "Phone Number:", txtPatientPhone, row++);
//        addFormRow(formPanel, gbc, "Date of Birth (YYYY-MM-DD):", txtDOB, row++);
//        addFormRow(formPanel, gbc, "Age:", txtAge, row++);
//
//        // Separator
//        JSeparator sep = new JSeparator();
//        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
//        formPanel.add(sep, gbc);
//        gbc.gridwidth = 1; // Reset
//
//        addFormRow(formPanel, gbc, "Symptoms:", txtSymptoms, row++);
//        addFormRow(formPanel, gbc, "Select Doctor:", cbDoctorName, row++);
//        addFormRow(formPanel, gbc, "Appointment Date (YYYY-MM-DD):", txtAppointmentDate, row++);
//        addFormRow(formPanel, gbc, "Time Slot:", cbAppointmentTime, row++);
//
//        add(formPanel, BorderLayout.CENTER);
//
//        // --- BUTTON PANEL ---
//        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
//        buttonPanel.setBackground(Color.WHITE);
//        buttonPanel.add(btnBook);
//        buttonPanel.add(btnCancel);
//        add(buttonPanel, BorderLayout.SOUTH);
//    }
//
//    private void addFormRow(JPanel panel, GridBagConstraints gbc, String labelText, JComponent inputComponent, int row) {
//        // Column 0: Label
//        gbc.gridx = 0;
//        gbc.gridy = row;
//        gbc.weightx = 0.3;
//        JLabel label = new JLabel(labelText);
//        label.setFont(LABEL_FONT);
//        panel.add(label, gbc);
//
//        // Column 1: Input Field
//        gbc.gridx = 1;
//        gbc.weightx = 0.7;
//        inputComponent.setFont(INPUT_FONT);
//        inputComponent.setPreferredSize(new Dimension(250, 30));
//        panel.add(inputComponent, gbc);
//    }
//
//    private void styleButton(JButton btn, Color bg) {
//        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
//        btn.setBackground(bg);
//        btn.setForeground(Color.WHITE);
//        btn.setFocusPainted(false);
//        btn.setBorderPainted(false);
//        btn.setPreferredSize(new Dimension(180, 40)); // Increased width slightly for English text
//    }
//
//    // --- CÁC HÀM GETTER LẤY DỮ LIỆU DẠNG CHUỖI (GIỮ NGUYÊN ĐỂ DÙNG NẾU CẦN) ---
//    public String getPatientName() { return txtPatientName.getText().trim(); }
//    public String getPatientPhone() { return txtPatientPhone.getText().trim(); }
//    public String getDOB() { return txtDOB.getText().trim(); }
//    public String getAge() { return txtAge.getText().trim(); }
//    public String getSymptoms() { return txtSymptoms.getText().trim(); }
//    public String getSelectedDoctor() { return (cbDoctorName.getSelectedItem() != null) ? cbDoctorName.getSelectedItem().toString() : ""; }
//    public String getAppointmentDate() { return txtAppointmentDate.getText().trim(); }
//    public String getSelectedTime() { return cbAppointmentTime.getSelectedItem().toString(); }
//
//    // CÁC HÀM GETTER TRẢ VỀ COMPONENT (ĐỂ CONTROLLER RESET FORM)
//    public JTextField getTxtPatientName() { return txtPatientName; }
//    public JTextField getTxtPatientPhone() { return txtPatientPhone; }
//    public JTextField getTxtDOB() { return txtDOB; }
//    public JTextField getTxtAge() { return txtAge; }
//    public JTextField getTxtSymptoms() { return txtSymptoms; }
//    public JTextField getTxtAppointmentDate() { return txtAppointmentDate; }
//    public JComboBox<String> getCbDoctorName() { return cbDoctorName; }
//    public JButton getBtnBook() { return btnBook; }
//    public JButton getBtnCancel() { return btnCancel; }
//}