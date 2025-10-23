package Java_project.Pattern;

import javax.swing.*;
import java.awt.*;

public class ContentPanel extends JPanel {
    public ContentPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(0x5A9B9B));
        setPreferredSize(new Dimension(1525, 670));
    }

    public void showPanel(JPanel panel) {
        // Xóa tất cả component cũ
        removeAll();

        // Thêm panel mới vào với GridBagConstraints rỗng (sẽ tự động căn giữa)
        add(panel, new GridBagConstraints());

        // Vẽ lại giao diện
        revalidate();
        repaint();
    }
}
