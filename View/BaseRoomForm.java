package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public abstract class BaseRoomForm extends JPanel {

    // Components
    protected JTextField idField;
    protected JTextField roomNoField;
    protected JComboBox<String> roomTypeCombo;
    protected JSpinner priceSpinner;
    protected JSpinner totalBedsSpinner;
    protected JSpinner availableBedsSpinner;
    protected JComboBox<String> statusCombo;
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
    public BaseRoomForm(String titleText, String saveButtonText) {
        initComponents(saveButtonText);
        styleComponents(titleText);
        layoutComponents();
    }

    /**
     * Chỉ khởi tạo các đối tượng
     */
    private void initComponents(String saveButtonText) {
        idField = new JTextField(15);
        roomNoField = new JTextField(15);

        String[] roomTypes = {"Standard", "Deluxe", "Suite", "Dormitory"};
        roomTypeCombo = new JComboBox<>(roomTypes);

        priceSpinner = new JSpinner(new SpinnerNumberModel(10000, 0, 100000000, 1000));
        totalBedsSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        availableBedsSpinner = new JSpinner(new SpinnerNumberModel(1, 0, 20, 1));

        String[] statuses = {"Available", "Full", "Under Maintenance"};
        statusCombo = new JComboBox<>(statuses);

        saveButton = new JButton(saveButtonText);
        cancelButton = new JButton("Cancel");
    }

    /**
     * SỬA LỖI: Xóa code "Auto create" để cho phép nhập ID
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
        // SỬA: Xóa 3 dòng sau để ô ID có thể nhập liệu
        // idField.setText("Auto create");
        // idField.setEditable(false);
        // idField.setBackground(disabledBgColor);
        idField.setFont(componentFont); // Giữ lại dòng này

        roomNoField.setFont(componentFont);
        roomTypeCombo.setFont(componentFont);
        priceSpinner.setFont(componentFont);
        totalBedsSpinner.setFont(componentFont);
        availableBedsSpinner.setFont(componentFont);
        statusCombo.setFont(componentFont);

        saveButton.setFont(labelFont);
        saveButton.setBackground(saveButtonColor);
        saveButton.setForeground(Color.WHITE);

        cancelButton.setFont(labelFont);
        cancelButton.setBackground(cancelButtonColor);
        cancelButton.setForeground(Color.WHITE);
    }

    /**
     * Tập trung code layout (Giữ nguyên)
     */
    private void layoutComponents() {
        setLayout(new GridBagLayout());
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
        add(createLabel("Room number:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(roomNoField, gbc);

        // Hàng 2: RoomType
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Room type:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(roomTypeCombo, gbc);

        // Hàng 3: Price
        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Price per day:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(priceSpinner, gbc);

        // Hàng 4: TotalBeds
        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Total beds:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(totalBedsSpinner, gbc);

        // Hàng 5: AvailableBeds
        gbc.gridx = 0; gbc.gridy = 5; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Available beds:", labelFont), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(availableBedsSpinner, gbc);

        // Hàng 6: Status
        gbc.gridx = 0; gbc.gridy = 6; gbc.anchor = GridBagConstraints.EAST;
        add(createLabel("Status:", labelFont), gbc);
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

    // Hàm helper
    private JLabel createLabel(String text, Font font) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        return label;
    }

    // GETTERS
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