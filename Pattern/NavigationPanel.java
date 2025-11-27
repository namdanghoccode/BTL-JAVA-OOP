package Java_project.Pattern;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;

public class NavigationPanel extends JPanel {
    private static final Color PANEL_BACKGROUND = new Color(0x5A9B9B);
    private static final Color BUTTON_COLOR = new Color(0xF0D9A0);
    private static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 16);
    private final LinkedHashMap<String, JButton> buttonMap; // Dùng để liên mapping tên nút với nút bấm

    // Hàm khởi tạo
    public NavigationPanel(String[] buttonLabels, int columns) {
        this.buttonMap = new LinkedHashMap<>();
        configurePanel(columns);
        createAndAddButtons(buttonLabels);
    }

    // Panel setting
    private void configurePanel(int columns) {
        GridLayout gridLayout = new GridLayout(0, 4, 10, 10);
        setLayout(gridLayout);
        setBackground(PANEL_BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0)); // Padding
    }

    // Hàm tạo và thêm nút vào giao diện (Navigation Panel)
    private void createAndAddButtons(String[] buttonLabels) {
        for (String label : buttonLabels) {
            JButton btn = new JButton(label);
            btn.setFont(BUTTON_FONT);
            btn.setBackground(BUTTON_COLOR);
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            this.buttonMap.put(label, btn);
            add(btn);
        }
    }

    // --- [MỚI] Hàm quan trọng để sửa lỗi "Cannot resolve method getButton" ---
    public JButton getButton(String buttonName) {
        // Lấy nút trực tiếp từ Map, rất nhanh và chính xác
        return buttonMap.get(buttonName);
    }


    // Gettters
    public LinkedHashMap<String, JButton> getButtonMap() {
        return this.buttonMap;
    }
}
