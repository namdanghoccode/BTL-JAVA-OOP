// TRONG FILE: EmployeeInforView.java
package hospital_management.View;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableModel;
import java.awt.*;

public class EmployeeInforView extends JPanel {

    private JTable employeeTable;
    private JScrollPane scrollPane;

    public EmployeeInforView() {
        // 1. Cấu hình panel chính (Giữ nguyên)
        setLayout(new GridBagLayout());
        setBackground(new Color(0x5A9B9B));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 2. Tạo bảng (Giữ nguyên)
        employeeTable = new JTable() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Không cho chỉnh sửa ô
            }
        };

        // 3. Tùy chỉnh giao diện bảng (Giữ nguyên)
        styleTable();

        // 4. Thêm bảng vào JScrollPane (Giữ nguyên)
        scrollPane = new JScrollPane(employeeTable);
        scrollPane.setPreferredSize(new Dimension(900, 500));

        // 5. Thêm vào panel (ở giữa) (Giữ nguyên)
        GridBagConstraints gbc = new GridBagConstraints();
        add(scrollPane, gbc);
    }

    // Làm đẹp bảng (Giữ nguyên)
    private void styleTable() {
        // Header, Nội dung (Giữ nguyên)
        JTableHeader header = employeeTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setOpaque(false);
        header.setBackground(new Color(0x004D4D));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);

        employeeTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        employeeTable.setRowHeight(28);
        employeeTable.setFillsViewportHeight(true);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        employeeTable.setSelectionBackground(new Color(0x76D7C4));
        employeeTable.setSelectionForeground(Color.BLACK);
        employeeTable.setShowGrid(true);
        employeeTable.setGridColor(Color.LIGHT_GRAY);

        // Màu xen kẽ (zebra)
        // Áp dụng EvenOddRenderer đã được sửa
        employeeTable.setDefaultRenderer(Object.class, new EvenOddRenderer());
    }

    // Renderer cho màu xen kẽ
    private static class EvenOddRenderer extends DefaultTableCellRenderer {
        private final Color ODD_ROW_COLOR = new Color(0xF2F2F2);
        private final Color EVEN_ROW_COLOR = Color.WHITE;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                      boolean isSelected, boolean hasFocus,
                                                      int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (!isSelected) {
                c.setBackground((row % 2 == 0) ? EVEN_ROW_COLOR : ODD_ROW_COLOR);
                c.setForeground(Color.BLACK);
            } else {
                c.setBackground(table.getSelectionBackground());
                c.setForeground(table.getSelectionForeground());
            }
            
            // <--- THAY ĐỔI QUAN TRỌNG: CẬP NHẬT CHỈ SỐ CỘT --->
            // Cấu trúc cột mới: 0: ID, 1: Name, 2: Address, 3: Gender, 4: DoB, 5: Position, 6: DeptName, 7: Salary

            // Lấy Column Count để tránh lỗi IndexOutOfBound
            int columnCount = table.getModel().getColumnCount();
            
            // Căn giữa cột ID (Cột 0)
            if (column == 0) {
                setHorizontalAlignment(SwingConstants.CENTER);
            } 
            // Căn phải cột Salary (Cột cuối cùng, index 7)
            // Vì DeptName đã được thêm vào, cột Salary là cột thứ 8 (index 7).
            else if (column == columnCount - 1) { 
                setHorizontalAlignment(SwingConstants.RIGHT);
            }
            // Các cột khác căn trái
            else {
                setHorizontalAlignment(SwingConstants.LEFT);
            }

            return c;
        }
    }

    // PHƯƠNG THỨC MỚI: Nhận dữ liệu từ Controller (Giữ nguyên)
    public void setEmployeeTableModel(TableModel tableModel) {
        employeeTable.setModel(tableModel);
    }
}