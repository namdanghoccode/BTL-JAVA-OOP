package Java_project.Pattern;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;

public class NavigationPanel extends JPanel {
    private static final Color PANEL_BACKGROUND = new Color(0x5A9B9B);
    private static final Color BUTTON_COLOR = new Color(0xF0D9A0);
    private static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 16);
    private static final String[] BUTTON_LABELS = {
           "All Patient Info", "Add Patient", "Update Patient Info", "Patient Discharge",
            "All Employee Info", "Add Employee", "Update Employee", "Delete Employee",
            "All Room Info", "Add Room", "Update Room", "Delete Room",
            "All Department Info", "Add Department", "Update Department", "Delete Department",
            "Logout"
    };
    private final LinkedHashMap<String, JButton> buttonMap;

    public NavigationPanel() {
        this.buttonMap = new LinkedHashMap<>();
        configurePanel();
        createAndAddButtons();
    }

    private void configurePanel() {
        GridLayout gridLayout = new GridLayout(0, 4, 10, 10);
        setLayout(gridLayout);
        setBackground(PANEL_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0)); // Padding
    }

    private void createAndAddButtons() {
        for (String label : BUTTON_LABELS) {
            JButton btn = new JButton(label);
            btn.setFont(BUTTON_FONT);
            btn.setBackground(BUTTON_COLOR);
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            this.buttonMap.put(label, btn);
            add(btn);
        }
    }

    public JButton getLogoutButton() {
        return this.buttonMap.get("Logout");
    }

    public LinkedHashMap<String, JButton> getButtonMap() {
        return this.buttonMap;
    }

    public JButton getButtonMap(String label) {
        return this.buttonMap.get(label);
    }
}
