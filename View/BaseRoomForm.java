package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

// 1. Đặt tên là "Base..." và khai báo là "abstract"
public abstract class BaseRoomForm extends JPanel {

    // 2. Đổi các component thành "protected"
    protected JTextField idField;
    protected JTextField roomNoField;
    protected JComboBox<String> roomTypeCombo;
    protected JSpinner priceSpinner;
    protected JSpinner totalBedsSpinner;
    protected JSpinner availableBedsSpinner;
    protected JComboBox<String> statusCombo;
    protected JButton saveButton;
    protected JButton cancelButton;

    protected final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    protected final Font componentFont = new Font("Segoe UI", Font.PLAIN, 14);

    /**
     * Constructor cho lớp cha.
     * @param titleText        Tiêu đề của panel (vd: "Thêm phòng")
     * @param saveButtonText   Chữ trên nút lưu (vd: "Lưu lại")
     */
    public BaseRoomForm(String titleText, String saveButtonText) {
        setLayout(new GridBagLayout());
        initializeComponents(saveButtonText); // 3. Truyền saveButtonText vào
        applyStyling(titleText);          // 4. Truyền titleText vào
        layoutComponents();
    }

    /**
     * Khởi tạo component, nhận text của nút "Lưu" làm tham số.
     */
    private void initializeComponents(String saveButtonText) {
        idField = new JTextField(15);
        roomNoField = new JTextField(15);

        String[] roomTypes = {"Standard", "Deluxe", "Suite", "Dormitory"};
        roomTypeCombo = new JComboBox<>(roomTypes);

        priceSpinner = new JSpinner(new SpinnerNumberModel(10000, 0, 100000000, 1000));
        totalBedsSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        availableBedsSpinner = new JSpinner(new SpinnerNumberModel(1, 0, 20, 1));

        String[] statuses = {"Available", "Full", "Under Maintenance"};
        statusCombo = new JComboBox<>(statuses);

        saveButton = new JButton(saveButtonText); // 5. Dùng text từ tham số
        cancelButton = new JButton("Cancel");
    }

    /**
     * Áp dụng styling, nhận text của Tiêu đề làm tham số.
     */
    private void applyStyling(String titleText) {
        setPreferredSize(new Dimension(800, 500));
        setBackground(Color.WHITE);

        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);

        // 6. Dùng titleText từ tham số
        Border title = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                titleText,
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                labelFont
        );
        setBorder(BorderFactory.createCompoundBorder(padding, title));

        // Styling chung (giữ nguyên)
        idField.setText("(Tự động tạo)");
        idField.setEditable(false);
        idField.setFont(componentFont);
        idField.setBackground(new Color(0xEEEEEE));

        roomNoField.setFont(componentFont);
        roomTypeCombo.setFont(componentFont);
        priceSpinner.setFont(componentFont);
        totalBedsSpinner.setFont(componentFont);
        availableBedsSpinner.setFont(componentFont);
        statusCombo.setFont(componentFont);

        saveButton.setFont(labelFont);
        saveButton.setBackground(new Color(0x004D4D));
        saveButton.setForeground(Color.WHITE);

        cancelButton.setFont(labelFont);
        cancelButton.setBackground(new Color(0xD32F2F));
        cancelButton.setForeground(Color.WHITE);
    }

    /**
     * Sắp xếp layout (giữ nguyên y hệt)
     */
    private void layoutComponents() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Hàng 0: ID
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("ID:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(idField, gbc);

        // Hàng 1: RoomNo
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Số phòng:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(roomNoField, gbc);

        // (Các hàng còn lại y hệt)
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Loại phòng:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(roomTypeCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Giá mỗi ngày:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(priceSpinner, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Tổng số giường:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(totalBedsSpinner, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Số giường trống:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(availableBedsSpinner, gbc);

        gbc.gridx = 0; gbc.gridy = 6; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Trạng thái:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(statusCombo, gbc);

        // Hàng 7: Nút bấm
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(20, 8, 8, 8);
        add(buttonPanel, gbc);
    }

    private JLabel createLabel(String text, Font font) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        return label;
    }

    // --- GETTERS ---
    public JTextField getIdField() { return idField; }
    public JTextField getRoomNoField() { return roomNoField; }
    public JComboBox<String> getRoomTypeCombo() { return roomTypeCombo; }
    public JSpinner getPriceSpinner() { return priceSpinner; }
    public JSpinner getTotalBedsSpinner() { return totalBedsSpinner; }
    public JSpinner getAvailableBedsSpinner() { return availableBedsSpinner; }
    public JComboBox<String> getStatusCombo() { return statusCombo; }
    public JButton getSaveButton() { return saveButton; }
    public JButton getCancelButton() { return cancelButton; }
}
