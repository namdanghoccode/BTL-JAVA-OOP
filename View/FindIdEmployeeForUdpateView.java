package hospital_management.View;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

// Chú ý: Tên file phải khớp chính xác với tên lớp: FindIdEmployeeForUdpateView.java
public class FindIdEmployeeForUdpateView extends JPanel { 

    private JTextField idNumberField;
    private JButton findButton;
    private JPanel contentHolderPanel; 

    // Constants cho Styling
    private final Font labelFont = new Font("Arial", Font.BOLD, 14);
    private final Font componentFont = new Font("Arial", Font.PLAIN, 14);
    private final Color panelBgColor = Color.WHITE;
    private final Insets componentInsets = new Insets(15, 15, 15, 15);
    private final Color mainBgColor = new Color(0x5A9B9B); // Màu nền chính (ReceptionView)

    public FindIdEmployeeForUdpateView() {
        initComponents();
        styleComponents();
        layoutComponents();
    }

    private void initComponents() {
        idNumberField = new JTextField(15);
        findButton = new JButton("Find Employee ID");
        contentHolderPanel = new JPanel(new GridBagLayout());
    }

    private void styleComponents() {
        // Cấu hình Panel chính
        setBackground(mainBgColor);
        
        // Cấu hình Panel chứa form (nằm ở giữa)
        Border titleBorder = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2),
            "FIND EMPLOYEE TO UPDATE",
            TitledBorder.CENTER,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 18),
            Color.BLACK
        );
        contentHolderPanel.setBorder(titleBorder);
        contentHolderPanel.setBackground(panelBgColor);

        // Cấu hình các components
        idNumberField.setFont(componentFont);
        
        findButton.setFont(labelFont);
        findButton.setBackground(new Color(0xF0D9A0)); // Màu nút
        findButton.setOpaque(true);
        findButton.setBorderPainted(false);
    }

    private void layoutComponents() {
        // Layout chính: Đặt contentHolderPanel vào giữa JPanel
        setLayout(new GridBagLayout());
        add(contentHolderPanel, new GridBagConstraints());
        
        // Layout cho contentHolderPanel
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = componentInsets;
        gbc.fill = GridBagConstraints.HORIZONTAL; 

        // Hàng 0: Label
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.weightx = 0; // Label không mở rộng
        contentHolderPanel.add(new JLabel("Employee ID:"), gbc);

        // Hàng 0: Text Field
        gbc.gridx = 1;
        gbc.weightx = 1.0; // Cho phép ô nhập liệu mở rộng
        gbc.anchor = GridBagConstraints.WEST;
        contentHolderPanel.add(idNumberField, gbc);

        // Hàng 1: Nút Tìm
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2; // Nút trải dài qua 2 cột
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 0; // Nút không mở rộng
        contentHolderPanel.add(findButton, gbc);
        
        // Thêm padding dưới cùng để căn chỉnh tốt hơn
        gbc.gridy = 2;
        contentHolderPanel.add(Box.createVerticalStrut(10), gbc); 
    }
    
    // Getters cho Controller
    public JTextField getIdNumberField() { return idNumberField; }
    public JButton getFindButton() { return findButton; }
    
    public void clearForm() {
        idNumberField.setText("");
    }
}