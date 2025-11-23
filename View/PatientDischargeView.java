package Java_project.View;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class PatientDischargeView extends JPanel {

    // Components
    private JTextField patientIdField;
    private JButton calculateButton;
    private JButton dischargeButton;

    // Invoice Display Fields (Read-only)
    private JLabel nameLabel, roomLabel, dateInLabel, dateOutLabel, daysLabel, priceLabel, totalLabel;
    private JLabel nameVal, roomVal, dateInVal, dateOutVal, daysVal, priceVal, totalVal;

    private JPanel infoPanel;

    // Constants
    private final Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    private final Font valueFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font totalFont = new Font("Segoe UI", Font.BOLD, 18);
    private final Color panelBgColor = Color.WHITE;

    public PatientDischargeView() {
        setLayout(new BorderLayout(10, 10));
        setBackground(panelBgColor);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initComponents();
        layoutComponents();
    }

    private void initComponents() {
        // Top Panel: Search
        patientIdField = new JTextField(15);
        calculateButton = new JButton("Calculate Bill");
        calculateButton.setBackground(new Color(0x3498DB));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setFont(labelFont);

        // Center Panel: Info
        infoPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        infoPanel.setBackground(panelBgColor);
        infoPanel.setBorder(BorderFactory.createTitledBorder(" Invoice Details "));

        nameLabel = new JLabel("Patient Name:"); nameLabel.setFont(labelFont);
        roomLabel = new JLabel("Room Number:"); roomLabel.setFont(labelFont);
        dateInLabel = new JLabel("Admission Date:"); dateInLabel.setFont(labelFont);
        dateOutLabel = new JLabel("Discharge Date:"); dateOutLabel.setFont(labelFont);
        priceLabel = new JLabel("Price Per Day:"); priceLabel.setFont(labelFont);
        daysLabel = new JLabel("Total Days:"); daysLabel.setFont(labelFont);
        totalLabel = new JLabel("TOTAL AMOUNT:"); totalLabel.setFont(totalFont); totalLabel.setForeground(Color.RED);

        nameVal = new JLabel("-"); nameVal.setFont(valueFont);
        roomVal = new JLabel("-"); roomVal.setFont(valueFont);
        dateInVal = new JLabel("-"); dateInVal.setFont(valueFont);
        dateOutVal = new JLabel("-"); dateOutVal.setFont(valueFont);
        priceVal = new JLabel("-"); priceVal.setFont(valueFont);
        daysVal = new JLabel("-"); daysVal.setFont(valueFont);
        totalVal = new JLabel("0 VND"); totalVal.setFont(totalFont); totalVal.setForeground(Color.RED);

        // Bottom Panel: Action
        dischargeButton = new JButton("Confirm Discharge & Pay");
        dischargeButton.setBackground(new Color(0xE74C3C)); // Red
        dischargeButton.setForeground(Color.WHITE);
        dischargeButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        dischargeButton.setEnabled(false); // Chỉ bật khi đã tính tiền
    }

    private void layoutComponents() {
        // 1. Top: Search
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        searchPanel.setBackground(panelBgColor);
        searchPanel.add(new JLabel("Enter Patient ID: "));
        searchPanel.add(patientIdField);
        searchPanel.add(calculateButton);
        add(searchPanel, BorderLayout.NORTH);

        // 2. Center: Details
        infoPanel.add(nameLabel); infoPanel.add(nameVal);
        infoPanel.add(roomLabel); infoPanel.add(roomVal);
        infoPanel.add(dateInLabel); infoPanel.add(dateInVal);
        infoPanel.add(dateOutLabel); infoPanel.add(dateOutVal);
        infoPanel.add(priceLabel); infoPanel.add(priceVal);
        infoPanel.add(daysLabel); infoPanel.add(daysVal);
        infoPanel.add(new JSeparator()); infoPanel.add(new JSeparator());
        infoPanel.add(totalLabel); infoPanel.add(totalVal);

        // Wrapper để căn giữa infoPanel
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(panelBgColor);
        centerWrapper.add(infoPanel);
        add(centerWrapper, BorderLayout.CENTER);

        // 3. Bottom: Button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(panelBgColor);
        bottomPanel.add(dischargeButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Setters để Controller điền dữ liệu
    public void setInvoiceDetails(String name, String room, String dateIn, String dateOut, String price, String days, String total) {
        nameVal.setText(name);
        roomVal.setText(room);
        dateInVal.setText(dateIn);
        dateOutVal.setText(dateOut);
        priceVal.setText(price);
        daysVal.setText(days);
        totalVal.setText(total + " VND");
        dischargeButton.setEnabled(true);
    }

    public void resetForm() {
        patientIdField.setText("");
        nameVal.setText("-");
        roomVal.setText("-");
        dateInVal.setText("-");
        dateOutVal.setText("-");
        priceVal.setText("-");
        daysVal.setText("-");
        totalVal.setText("0 VND");
        dischargeButton.setEnabled(false);
    }

    public JTextField getPatientIdField() { return patientIdField; }
    public JButton getCalculateButton() { return calculateButton; }
    public JButton getDischargeButton() { return dischargeButton; }
}