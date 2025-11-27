package Java_project.View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class RegisterScheduleView extends JPanel {

    private JTable scheduleTable;
    private JScrollPane scrollPane;
    private JButton saveButton;
    private JButton cancelButton;
    private JLabel titleLabel;
    private JLabel doctorNameLabel;

    private final String[] COLUMN_NAMES = {"Day", "Schedule Status"}; // Đổi tên cột chung chung

    public RegisterScheduleView() {
        setLayout(new BorderLayout(20, 20));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
        layoutComponents();
    }

    private void initComponents() {
        // Mặc định khởi tạo ở chế độ Edit (Checkbox)
        DefaultTableModel model = new DefaultTableModel(COLUMN_NAMES, 0);

        scheduleTable = new JTable(model);
        scheduleTable.setRowHeight(35); // Tăng chiều cao hàng cho đẹp
        scheduleTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        scheduleTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        scheduleTable.getTableHeader().setReorderingAllowed(false);

        saveButton = new JButton("Save Schedule");
        cancelButton = new JButton("Back"); // Đổi tên thành Back cho hợp lý
        styleButton(saveButton, new Color(0x004D4D));
        styleButton(cancelButton, new Color(0xD32F2F));

        scrollPane = new JScrollPane(scheduleTable);

        titleLabel = new JLabel("Doctor Schedule");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        doctorNameLabel = new JLabel("Doctor: ...");
        doctorNameLabel.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        doctorNameLabel.setForeground(new Color(0x004D4D));
        doctorNameLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Cài đặt mặc định là Edit Mode
        setTableToEditMode();
    }

    // ... (Phần layoutComponents và styleButton GIỮ NGUYÊN) ...
    private void layoutComponents() {
        JPanel northPanel = new JPanel(new GridLayout(2, 1));
        northPanel.setBackground(Color.WHITE);
        northPanel.add(titleLabel);
        northPanel.add(doctorNameLabel);
        add(northPanel, BorderLayout.NORTH);

        scrollPane.setPreferredSize(new Dimension(400, 300));
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        centerPanel.add(scrollPane);
        add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
    }

    // =========================================================
    // [LOGIC MỚI] CHUYỂN ĐỔI CHẾ ĐỘ BẢNG
    // =========================================================

    /**
     * Chế độ Sửa: Cột 2 là Checkbox (Boolean)
     */
    public void setTableToEditMode() {
        DefaultTableModel model = new DefaultTableModel(COLUMN_NAMES, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                return (column == 1) ? Boolean.class : String.class; // Checkbox
            }
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1; // Cho phép sửa
            }
        };
        scheduleTable.setModel(model);
        saveButton.setVisible(true); // Hiện nút Save
    }

    /**
     * Chế độ Xem: Cột 2 là Chữ (String)
     */
    public void setTableToViewMode() {
        DefaultTableModel model = new DefaultTableModel(COLUMN_NAMES, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                return String.class; // Chữ thường
            }
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho sửa
            }
        };
        scheduleTable.setModel(model);
        saveButton.setVisible(false); // Ẩn nút Save
    }

    // --- Các hàm Setter/Getter ---
    public void setFormTitle(String title) { this.titleLabel.setText(title); }
    public void setDoctorName(String name) { this.doctorNameLabel.setText("Doctor: " + name); }
    public JTable getScheduleTable() { return scheduleTable; }
    public JButton getSaveButton() { return saveButton; }
    public JButton getCancelButton() { return cancelButton; }
}