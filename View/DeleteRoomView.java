package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class DeleteRoomView extends JPanel {

    // 1. Khai báo tất cả components ở trên cùng
    private JTextField roomNoField;
    private JButton deleteButton;
    private JLabel titleLabel; // Tách label ra
    private JPanel contentHolderPanel; // Panel con để căn giữa

    // 2. Định nghĩa các hằng số styling
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private final Font componentFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Color buttonColor = new Color(0xD9534F);
    private final Color panelBgColor = Color.WHITE;
    private final Dimension panelSize = new Dimension(800, 500);
    private final Insets componentInsets = new Insets(8, 8, 8, 8);

    /**
     * Constructor (Hàm khởi tạo)
     * Giờ đây chỉ còn gọi các hàm helper, rất sạch sẽ.
     */
    public DeleteRoomView() {
        initComponents();
        styleComponents();
        layoutComponents();
    }

    /**
     * Chỉ khởi tạo các đối tượng (dùng 'new')
     */
    private void initComponents() {
        titleLabel = new JLabel("Nhập số phòng cần xóa:");
        roomNoField = new JTextField(15);
        deleteButton = new JButton("Xóa phòng");

        // Panel con dùng để nhóm các component
        contentHolderPanel = new JPanel(new GridBagLayout());
    }

    /**
     * Đây là hàm styling riêng mà bạn muốn.
     * Tập trung TOÀN BỘ code về Font, Color, Border vào đây.
     */
    private void styleComponents() {
        // 1. Styling cho panel chính (this)
        setBackground(panelBgColor);
        setPreferredSize(panelSize);
        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
        Border titleBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " Xóa phòng ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                labelFont
        );
        setBorder(BorderFactory.createCompoundBorder(padding, titleBorder));

        // 2. Styling cho panel con
        contentHolderPanel.setBackground(panelBgColor); // Đồng bộ nền

        // 3. Styling cho các components
        titleLabel.setFont(labelFont);
        roomNoField.setFont(componentFont);

        deleteButton.setFont(labelFont);
        deleteButton.setBackground(buttonColor);
        deleteButton.setForeground(Color.WHITE);
    }

    /**
     * Tập trung TOÀN BỘ code về Layout (add, GridBagLayout, GridBagConstraints) vào đây.
     */
    private void layoutComponents() {
        // 1. Sắp xếp các component VÀO TRONG panel con (contentHolderPanel)
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = componentInsets;

        // Hàng 0: Label
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        contentHolderPanel.add(titleLabel, gbc);

        // Hàng 0: Text Field
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        contentHolderPanel.add(roomNoField, gbc);

        // Hàng 1: Nút Xóa
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        contentHolderPanel.add(deleteButton, gbc);

        // 2. Thêm panel con VÀO panel chính (để căn giữa)
        // Dùng GBL cho panel chính để căn giữa panel con
        setLayout(new GridBagLayout());
        add(contentHolderPanel, new GridBagConstraints());
    }

    // --- Getters cho Controller (Không thay đổi) ---
    public JTextField getRoomNoField() {
        return roomNoField;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public DeleteRoomView resetForm() {
        roomNoField.setText("");
        return this;
    }
}