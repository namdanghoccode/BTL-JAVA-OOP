package Java_project.Controller;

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

    // Gán sự kiện cho tất cả các nút dựa trên actionMap
    public void attachListeners() {
        for (Map.Entry<String, JButton> entry : buttonMap.entrySet()) {
            String buttonLabel = entry.getKey();
            JButton button = entry.getValue();

            Runnable action = actionMap.get(buttonLabel);

            if (action != null) {
                button.addActionListener(e -> action.run());
            }
        }
    }
}