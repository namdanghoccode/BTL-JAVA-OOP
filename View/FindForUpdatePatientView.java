package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

// THAY ĐỔI: Tên class
public class FindForUpdatePatientView extends JPanel {

    // 1. Components
    private JTextField patientIdField; // THAY ĐỔI: Từ roomNoField sang patientIdField
    private JButton findButton;
    private JLabel titleLabel;
    private JPanel contentHolderPanel; // Panel con để căn giữa

    // 2. Styling Constants (GIỮ NGUYÊN)
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private final Font componentFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Color panelBgColor = Color.WHITE;
    private final Dimension panelSize = new Dimension(800, 500);
    private final Insets componentInsets = new Insets(8, 8, 8, 8);

    /**
     * Constructor
     */
    public FindForUpdatePatientView() {
        initComponents();
        styleComponents();
        layoutComponents();
    }

    /**
     * Chỉ khởi tạo các đối tượng
     */
    private void initComponents() {
        // THAY ĐỔI: Nhãn và trường tìm kiếm cho Patient ID
        titleLabel = new JLabel("Patient ID:");
        patientIdField = new JTextField(15);

        findButton = new JButton("Find");
        contentHolderPanel = new JPanel(new GridBagLayout());
    }

    /**
     * Tập trung code styling (Font, Color, Border)
     */
    private void styleComponents() {
        // 1. Panel chính (this)
        setBackground(panelBgColor);
        setPreferredSize(panelSize);
        Border padding = BorderFactory.createEmptyBorder(10, 10, 10, 10);

        // THAY ĐỔI: Tiêu đề của khung
        Border titleBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                " Patient need to update ", // THAY ĐỔI
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                labelFont
        );
        setBorder(BorderFactory.createCompoundBorder(padding, titleBorder));

        // 2. Panel con
        contentHolderPanel.setBackground(panelBgColor);

        // 3. Components
        titleLabel.setFont(labelFont);
        patientIdField.setFont(componentFont); // THAY ĐỔI
        findButton.setFont(labelFont);
    }

    /**
     * Tập trung code layout (add, GridBagConstraints)
     */
    private void layoutComponents() {
        // 1. Thêm components vào panel con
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
        contentHolderPanel.add(patientIdField, gbc); // THAY ĐỔI

        // Hàng 1: Nút Tìm
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        contentHolderPanel.add(findButton, gbc);

        // 2. Thêm panel con vào panel chính (để căn giữa)
        setLayout(new GridBagLayout());
        add(contentHolderPanel, new GridBagConstraints());
    }

    // Getters cho Controller
    // THAY ĐỔI: Getter cho patientIdField
    public JTextField getPatientIdField() {
        return patientIdField;
    }

    public JButton getFindButton() {
        return findButton;
    }

    // THAY ĐỔI: Hàm resetForm
    public FindForUpdatePatientView resetForm() {
        patientIdField.setText(""); // THAY ĐỔI
        return this;
    }
}