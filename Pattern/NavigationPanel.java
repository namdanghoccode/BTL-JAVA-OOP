package hospital_management.Pattern;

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
    // Biến đã được đặt tên đúng là buttonMap (instance variable)
    private final LinkedHashMap<String, JButton> buttonMap; 

    // Hàm khởi tạo
    public NavigationPanel() {
        this.buttonMap = new LinkedHashMap<>();
        configurePanel();
        createAndAddButtons();
    }

    // Panel setting
    private void configurePanel() {
        GridLayout gridLayout = new GridLayout(0, 4, 10, 10);
        setLayout(gridLayout);
        setBackground(PANEL_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0)); // Padding
    }

    // Hàm tạo và thêm nút vào giao diện (Navigation Panel)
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

    // Gettters
    public LinkedHashMap<String, JButton> getButtonMap() {
        return this.buttonMap;
    }

    // ĐÃ SỬA LỖI: Sử dụng this.buttonMap.get()
    public JButton getLogoutButton() {
        return this.buttonMap.get("Logout");
    }
    
    // ĐÃ SỬA LỖI: Sử dụng this.buttonMap.get()
    public JButton getAllEmployeeButton() {
        return this.buttonMap.get("All Employee Info");
    }

    // ==========================================================
    // THÊM MỚI: Phương thức getter tổng quát cho Controller
    // ==========================================================
    /**
     * Trả về đối tượng JButton tương ứng với nhãn được cung cấp.
     * @param label Nhãn của nút (phải khớp với BUTTON_LABELS).
     * @return JButton tương ứng.
     */
    // ĐÃ SỬA LỖI: Sử dụng this.buttonMap.get()
    public JButton getButton(String label) {
        return this.buttonMap.get(label);
    }
    // ==========================================================
}