package hospital_management.Pattern;

import javax.swing.*;
import java.awt.*;

public class ContentPanel extends JPanel {
    public ContentPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(0x5A9B9B));
        setPreferredSize(new Dimension(1525, 670));
    }
    
    // =======================================================
    // PHƯƠNG THỨC MỚI ĐÃ THÊM: showPanel()
    // =======================================================
    /**
     * Xóa panel hiện tại và thay thế bằng panel mới.
     * @param newPanel Panel mới cần hiển thị.
     */
    public void showPanel(JPanel newPanel) {
        // 1. Xóa tất cả các thành phần (View con) hiện tại
        removeAll(); 
        
        // 2. Thêm View con mới (Giả sử GridBagLayout để căn giữa)
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.CENTER;
        add(newPanel, gbc);
        
        // 3. Yêu cầu Container cập nhật lại layout và vẽ lại
        revalidate();
        repaint();
    }
}