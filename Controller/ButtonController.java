package Java_project.Controller;

import javax.swing.JButton;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer; // Sử dụng Consumer cho hành động mặc định

public class ButtonController {
    private final LinkedHashMap<String, JButton> buttonMap;
    private final Map<String, Runnable> actionMap;

    /**
     * Khởi tạo ButtonController.
     * @param buttonMap Map (Tên nút -> JButton) từ NavigationPanel
     * @param actionMap Map (Tên nút -> Runnable) từ ReceptionController
     */
    public ButtonController(LinkedHashMap<String, JButton> buttonMap, Map<String, Runnable> actionMap) {
        this.buttonMap = buttonMap;
        this.actionMap = actionMap;
    }

    //Thực hiện việc gắn tất cả các listener.
    public void attachListeners() {
        // Lặp qua tất cả các nút
        for (Map.Entry<String, JButton> entry : buttonMap.entrySet()) {
            String buttonLabel = entry.getKey();
            JButton button = entry.getValue();

            // 1. Lấy hành động (action) tương ứng từ Map
            Runnable action = actionMap.get(buttonLabel);

            // 2. Gán hành động
            if (action != null) {
                // Nếu tìm thấy hành động -> gán nó
                button.addActionListener(e -> action.run());
            }
        }
    }
}
