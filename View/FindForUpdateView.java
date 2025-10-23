package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class FindForUpdateView extends JPanel {
    private JTextField roomNoField;
    private JButton findButton;

    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private final Font componentFont = new Font("Segoe UI", Font.PLAIN, 14);

    public FindForUpdateView() {
        // 1. Thiết lập Panel chính (giống các form khác)
        setPreferredSize(new Dimension(800, 500));
        setBackground(Color.WHITE);
        setLayout(new GridBagLayout()); // Dùng GBL để căn giữa

        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);
        Border title = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " Tìm phòng để cập nhật ",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                labelFont
        );
        setBorder(BorderFactory.createCompoundBorder(padding, title));

        // 2. Tạo một panel con để chứa các thành phần tìm kiếm
        JPanel findPanel = new JPanel(new GridBagLayout());
        findPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        // Hàng 0: Label
        gbc.gridy = 0;
        gbc.gridx = 0; gbc.anchor = GridBagConstraints.EAST;
        JLabel label = new JLabel("Nhập số phòng:");
        label.setFont(labelFont);
        findPanel.add(label, gbc);

        // Hàng 0: Text Field
        roomNoField = new JTextField(15);
        roomNoField.setFont(componentFont);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        findPanel.add(roomNoField, gbc);

        // Hàng 1: Nút Tìm
        findButton = new JButton("Tìm phòng");
        findButton.setFont(labelFont);
        gbc.gridy = 1;
        gbc.gridx = 0; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        findPanel.add(findButton, gbc);

        // 3. Thêm panel con vào panel chính (để căn giữa)
        add(findPanel, new GridBagConstraints());
    }

    // --- Getters cho Controller ---
    public JTextField getRoomNoField() {
        return roomNoField;
    }

    public JButton getFindButton() {
        return findButton;
    }

    /**
     * Reset form về trạng thái ban đầu (xóa text).
     */
    public FindForUpdateView resetForm() {
        roomNoField.setText("");
        return this;
    }
}
