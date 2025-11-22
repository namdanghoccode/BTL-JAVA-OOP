package hospital_management.Controller;

import javax.swing.JButton;
import java.util.LinkedHashMap;
import java.util.Map;

public class ButtonController {
    private final LinkedHashMap<String, JButton> buttonMap;
    private final Map<String, Runnable> actionMap;


    public ButtonController(LinkedHashMap<String, JButton> buttonMap, Map<String, Runnable> actionMap) {
        this.buttonMap = buttonMap;
        this.actionMap = actionMap;
    }

    // Gán tất cả các listeners
    public void attachListeners() {
        // Lặp qua tất cả các nút
        for (Map.Entry<String, JButton> entry : buttonMap.entrySet()) {
            String buttonLabel = entry.getKey();
            JButton button = entry.getValue();

            // 1. Lấy hành động (action) tương ứng từ Map
            Runnable action = actionMap.get(buttonLabel);

            // 2. Gán hành động
            if (action != null) {
                // Nếu tìm thấy hành động -> gán nó và thực hiện hành động
                button.addActionListener(e -> action.run());
            }
        }
    }
}