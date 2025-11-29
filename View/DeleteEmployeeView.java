// TẠO FILE MỚI: DeleteEmployeeView.java
package Java_project.View;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

public class DeleteEmployeeView extends JPanel {
    // Components
    private JTextField idNumberField;
    private JButton deleteButton;
    private JPanel contentHolderPanel; 

    // Constants cho Styling
    private final Font labelFont = new Font("Arial", Font.BOLD, 14);
    private final Font componentFont = new Font("Arial", Font.PLAIN, 14);
    private final Color panelBgColor = Color.WHITE;
    private final Insets componentInsets = new Insets(15, 15, 15, 15);
    private final Color mainBgColor = new Color(0x5A9B9B); 

    public DeleteEmployeeView() {
        initComponents();
        styleComponents();
        layoutComponents();
    }

    private void initComponents() {
        idNumberField = new JTextField(15);
        deleteButton = new JButton("Delete Employee"); // Đổi tên nút
        contentHolderPanel = new JPanel(new GridBagLayout());
    }

    private void styleComponents() {
        setBackground(mainBgColor);
        
        Border titleBorder = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2),
            "DELETE EMPLOYEE BY ID", // Đổi tiêu đề
            TitledBorder.CENTER,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 18),
            Color.BLACK
        );
        contentHolderPanel.setBorder(titleBorder);
        contentHolderPanel.setBackground(panelBgColor);

        idNumberField.setFont(componentFont);
        
        deleteButton.setFont(labelFont);
        deleteButton.setBackground(new Color(0xE74C3C)); // Màu đỏ (Cảnh báo)
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setOpaque(true);
        deleteButton.setBorderPainted(false);
    }

    private void layoutComponents() {
        setLayout(new GridBagLayout());
        add(contentHolderPanel, new GridBagConstraints());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = componentInsets;
        gbc.fill = GridBagConstraints.HORIZONTAL; 

        // Hàng 0: Label
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.weightx = 0;
        contentHolderPanel.add(new JLabel("Employee ID:"), gbc);

        // Hàng 0: Text Field
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.WEST;
        contentHolderPanel.add(idNumberField, gbc);

        // Hàng 1: Nút Xóa
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2; 
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 0;
        contentHolderPanel.add(deleteButton, gbc);
        
        gbc.gridy = 2;
        contentHolderPanel.add(Box.createVerticalStrut(10), gbc); 
    }
    
    // Getters
    public JTextField getIdNumberField() { return idNumberField; }
    public JButton getDeleteButton() { return deleteButton; }
    
    public void clearForm() {
        idNumberField.setText("");
    }
}