package Java_project.View;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class AppointmentDoctorView extends JPanel {
    private JTable table;
    private JScrollPane scrollPane;

    public AppointmentDoctorView() {
        // 1. Thiết lập Layout
        setLayout(new BorderLayout());
        setBackground(new Color(0x5A9B9B));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 2. Khởi tạo bảng
        table = new JTable();
        table.setDefaultEditor(Object.class, null); // Không cho sửa
        styleTable();

        // 3. Tạo thanh cuộn
        scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(1100, 650));

        // 4. Thêm vào Panel
        add(scrollPane, BorderLayout.CENTER);
    }

    private void styleTable() {
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(0x004D4D));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, centerRenderer);

        table.setShowGrid(true);
        table.setGridColor(Color.LIGHT_GRAY);
    }

    public JTable getTable() {
        return table;
    }
}