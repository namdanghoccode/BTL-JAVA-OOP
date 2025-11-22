package hospital_management.View;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class DepartmentView extends JPanel {

    private JTable departmentTable;
    private JScrollPane scrollPane;

    public DepartmentView() {
        // 1. Thiết lập layout và background cho JPanel CHÍNH (DepartmentView)
        setLayout(new GridBagLayout());
        setBackground(new Color(0x5A9B9B)); // Màu nền
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 2. Tạo Bảng (JTable) và JScrollPane

        // Khởi tạo JTable với 5 cột theo yêu cầu
        departmentTable = new JTable(new DefaultTableModel(
                new Object[][] {},
                new String[] {"Name Department", "Department ID", "Name Head Doctor", "Head Doctor ID", "Location"}
        ){
            @Override
            public boolean isCellEditable(int row, int column) {
                // Không cho phép chỉnh sửa ô trực tiếp
                return false;
            }
        });

        // 3. TÙY CHỈNH LÀM ĐẸP BẢNG
        styleTable();

        // Đặt JTable vào một JScrollPane
        scrollPane = new JScrollPane(departmentTable);

        // Đặt kích thước mong muốn cho JScrollPane
        scrollPane.setPreferredSize(new Dimension(800, 500));

        // 4. Thêm JScrollPane vào DepartmentView (JPanel chính)
        GridBagConstraints gbc = new GridBagConstraints();
        add(scrollPane, gbc);
    }

    // Làm đẹp cho Table
    private void styleTable() {
        // 1. Làm đẹp Header
        JTableHeader header = departmentTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setOpaque(false);
        header.setBackground(new Color(0x004D4D)); // Màu nền tối
        header.setForeground(Color.WHITE); // Chữ màu trắng
        header.setReorderingAllowed(false); // Không cho kéo thả cột

        // 2. Làm đẹp Nội dung Bảng
        departmentTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        departmentTable.setRowHeight(28); // Tăng chiều cao hàng
        departmentTable.setFillsViewportHeight(true);
        departmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Chỉ cho chọn 1 hàng

        // Đặt màu khi chọn hàng
        departmentTable.setSelectionBackground(new Color(0x76D7C4));
        departmentTable.setSelectionForeground(Color.BLACK);

        // Thêm đường lưới (grid)
        departmentTable.setShowGrid(true);
        departmentTable.setGridColor(Color.LIGHT_GRAY);

        // 3. Canh giữa nội dung một số cột ID
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // Canh giữa cột "Department ID" (cột 1) và "Head Doctor ID" (cột 3)
        departmentTable.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        departmentTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        // 4. Thêm màu xen kẽ (Zebra Striping)
        departmentTable.setDefaultRenderer(Object.class, new EvenOddRenderer());
    }

    // Getters
    public JTable getDepartmentTable() {
        return departmentTable;
    }

    // Render các hàng để có màu xem kẽ
    private static class EvenOddRenderer extends DefaultTableCellRenderer {

        private final Color ODD_ROW_COLOR = new Color(0xF2F2F2); // Màu xám rất nhạt
        private final Color EVEN_ROW_COLOR = Color.WHITE;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {

            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            // Tô màu xen kẽ khi không được chọn
            if (!isSelected) {
                if (row % 2 == 0) {
                    c.setBackground(EVEN_ROW_COLOR);
                } else {
                    c.setBackground(ODD_ROW_COLOR);
                }
                c.setForeground(table.getForeground());
            } else {
                // Sử dụng màu lựa chọn của bảng
                c.setBackground(table.getSelectionBackground());
                c.setForeground(table.getSelectionForeground());
            }

            // Áp dụng lại căn lề: Căn giữa cho cột 1 (Department ID) và cột 3 (Head Doctor ID)
            if (column == 1 || column == 3) {
                setHorizontalAlignment(SwingConstants.CENTER);
            } else {
                setHorizontalAlignment(SwingConstants.LEFT);
            }
            return c;
        }
    }
}