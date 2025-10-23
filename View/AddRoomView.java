package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class AddRoomView extends JPanel {

    // --- Các thành phần của Form ---
    private JTextField idField;
    private JTextField roomNoField;
    private JComboBox<String> roomTypeCombo;
    private JSpinner priceSpinner;
    private JSpinner totalBedsSpinner;
    private JSpinner availableBedsSpinner;
    private JComboBox<String> statusCombo;

    private JButton saveButton;
    private JButton cancelButton;

    // --- Font chung (chuyển thành biến instance) ---
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private final Font componentFont = new Font("Segoe UI", Font.PLAIN, 14);

    public AddRoomView() {
        // 1. Thiết lập layout chính
        setLayout(new GridBagLayout());

        // 2. Khởi tạo các component
        initializeComponents();

        // 3. Tách riêng phần styling
        applyStyling();

        // 4. Sắp xếp các component lên panel
        layoutComponents();
    }

    /**
     * Khởi tạo tất cả các đối tượng component.
     */
    private void initializeComponents() {
        idField = new JTextField(15);
        roomNoField = new JTextField(15); // <-- KHỞI TẠO

        String[] roomTypes = {"Standard", "Deluxe", "Suite", "Dormitory"};
        roomTypeCombo = new JComboBox<>(roomTypes);

        priceSpinner = new JSpinner(new SpinnerNumberModel(10000, 0, 100000000, 1000));
        totalBedsSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        availableBedsSpinner = new JSpinner(new SpinnerNumberModel(1, 0, 20, 1));

        String[] statuses = {"Available", "Full", "Under Maintenance"};
        statusCombo = new JComboBox<>(statuses);

        saveButton = new JButton("Lưu lại");
        cancelButton = new JButton("Hủy bỏ");
    }

    /**
     * Nơi tập trung tất cả code styling (font, color, border, size).
     */
    private void applyStyling() {
        // --- 1. Panel chính ---
        setPreferredSize(new Dimension(800, 500));
        setBackground(Color.WHITE);

        // --- 2. Border & Tiêu đề ---
        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
        Border title = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " Thêm phòng ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                labelFont // Dùng font đã định nghĩa
        );
        setBorder(BorderFactory.createCompoundBorder(padding, title));

        // --- 3. Styling cho từng Component ---
        idField.setText("(Tự động tạo)");
        idField.setEditable(false);
        idField.setFont(componentFont);
        idField.setBackground(new Color(0xEEEEEE));

        roomNoField.setFont(componentFont); // <-- STYLE MỚI

        roomTypeCombo.setFont(componentFont);
        priceSpinner.setFont(componentFont);
        totalBedsSpinner.setFont(componentFont);
        availableBedsSpinner.setFont(componentFont);
        statusCombo.setFont(componentFont);

        // --- 4. Styling Nút bấm ---
        saveButton.setFont(labelFont);
        saveButton.setBackground(new Color(0x004D4D));
        saveButton.setForeground(Color.WHITE);

        cancelButton.setFont(labelFont);
        cancelButton.setBackground(new Color(0xD32F2F));
        cancelButton.setForeground(Color.WHITE);
    }

    /**
     * Sắp xếp các component đã khởi tạo lên panel bằng GridBagLayout.
     */
    private void layoutComponents() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ----- Hàng 0: ID -----
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("ID:", labelFont), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(idField, gbc);

        // ----- Hàng 1: RoomNo (MỚI) -----
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Số phòng:", labelFont), gbc); // <-- MỚI

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(roomNoField, gbc); // <-- MỚI

        // ----- Hàng 2: RoomType -----
        gbc.gridx = 0;
        gbc.gridy = 2; // <-- Thay đổi
        gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Loại phòng:", labelFont), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(roomTypeCombo, gbc);

        // ----- Hàng 3: PricePerDay -----
        gbc.gridx = 0;
        gbc.gridy = 3; // <-- Thay đổi
        gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Giá mỗi ngày:", labelFont), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(priceSpinner, gbc);

        // ----- Hàng 4: TotalBeds -----
        gbc.gridx = 0;
        gbc.gridy = 4; // <-- Thay đổi
        gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Tổng số giường:", labelFont), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(totalBedsSpinner, gbc);

        // ----- Hàng 5: AvailableBeds -----
        gbc.gridx = 0;
        gbc.gridy = 5; // <-- Thay đổi
        gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Số giường trống:", labelFont), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(availableBedsSpinner, gbc);

        // ----- Hàng 6: Status -----
        gbc.gridx = 0;
        gbc.gridy = 6; // <-- Thay đổi
        gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Trạng thái:", labelFont), gbc);

        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        add(statusCombo, gbc);

        // ----- Hàng 7: Các nút bấm -----
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(Color.WHITE); // Nền panel nút phải trong suốt
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        gbc.gridx = 0;
        gbc.gridy = 7; // <-- Thay đổi
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(20, 8, 8, 8);
        add(buttonPanel, gbc);
    }

    /**
     * Phương thức trợ giúp tạo JLabel với font đã định.
     */
    private JLabel createLabel(String text, Font font) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        return label;
    }

    // --- GETTERS ---
    // (Bao gồm cả getter mới)

    public JTextField getIdField() {
        return idField;
    }

    public JTextField getRoomNoField() { // <-- GETTER MỚI
        return roomNoField;
    }

    public JComboBox<String> getRoomTypeCombo() {
        return roomTypeCombo;
    }

    public JSpinner getPriceSpinner() {
        return priceSpinner;
    }

    public JSpinner getTotalBedsSpinner() {
        return totalBedsSpinner;
    }

    public JSpinner getAvailableBedsSpinner() {
        return availableBedsSpinner;
    }

    public JComboBox<String> getStatusCombo() {
        return statusCombo;
    }

    public JButton getSaveButton() {
        return saveButton;
    }

    public JButton getCancelButton() {
        return cancelButton;
    }
}