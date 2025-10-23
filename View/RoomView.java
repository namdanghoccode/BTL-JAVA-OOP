package Java_project.View;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class RoomView extends JPanel {

    private JTable roomTable;
    private JScrollPane scrollPane;

    public RoomView() {
        // 1. Thiết lập layout và background cho JPanel CHÍNH (RoomView)

        // Sử dụng GridBagLayout để có thể canh giữa thành phần con
        setLayout(new GridBagLayout());

        // Đặt màu nền cho panel chính
        setBackground(new Color(0x5A9B9B)); // Màu 0x5A9B9B

        // Giữ lại phần đệm (padding) xung quanh
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 2. Tạo Bảng (JTable) và JScrollPane

        // Khởi tạo JTable
        roomTable = new JTable(new DefaultTableModel(
                new Object[][] {},
                new String[] {"ID", "RoomNo", "RoomType", "PricePerDay", "TotalBeds", "AvailableBeds", "Status"}
        ){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        // 3. TÙY CHỈNH LÀM ĐẸP BẢNG (Goal 4)
        styleTable();

        // Đặt JTable vào một JScrollPane
        scrollPane = new JScrollPane(roomTable);

        // (QUAN TRỌNG - Goal 1) Đặt kích thước mong muốn cho JScrollPane
        // Điều này ngăn nó co lại quá nhỏ hoặc dãn ra vô hạn.
        // Bạn có thể thay đổi kích thước này cho phù hợp.
        scrollPane.setPreferredSize(new Dimension(800, 500));

        // 4. Thêm JScrollPane vào RoomView (JPanel chính)

        // Tạo một đối tượng GridBagConstraints.
        // Không cần set gì cả, gbc mặc định sẽ đặt component
        // vào giữa (cả ngang và dọc) và không cho nó co dãn.
        GridBagConstraints gbc = new GridBagConstraints();
        add(scrollPane, gbc);
    }

    /**
     * Phương thức riêng tư để gom tất cả các cài đặt làm đẹp JTable
     */
    private void styleTable() {
        // --- 1. Làm đẹp Header (Tiêu đề cột) ---
        JTableHeader header = roomTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setOpaque(false);
        header.setBackground(new Color(0x004D4D)); // Màu nền tối hơn
        header.setForeground(Color.WHITE); // Chữ màu trắng
        header.setReorderingAllowed(false); // Không cho kéo thả cột (đã có)

        // --- 2. Làm đẹp Nội dung Bảng ---
        roomTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        roomTable.setRowHeight(28); // Tăng chiều cao hàng
        roomTable.setFillsViewportHeight(true); // Đảm bảo bảng lấp đầy JScrollPane
        roomTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Chỉ cho chọn 1 hàng

        // Đặt màu khi chọn hàng
        roomTable.setSelectionBackground(new Color(0x76D7C4));
        roomTable.setSelectionForeground(Color.BLACK);

        // Thêm đường lưới (grid)
        roomTable.setShowGrid(true);
        roomTable.setGridColor(Color.LIGHT_GRAY);

        // --- 3. Canh giữa nội dung một số cột ---
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        roomTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // ID
        roomTable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer); // Price
        roomTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); // TotalBeds
        roomTable.getColumnModel().getColumn(4).setCellRenderer(centerRenderer); // AvailableBeds

        // --- 4. Thêm màu xen kẽ (Zebra Striping) ---
        // Sử dụng một custom renderer (xem class bên dưới)
        roomTable.setDefaultRenderer(Object.class, new EvenOddRenderer());
    }

    // --- GETTERS ---
    public JTable getRoomTable() {
        return roomTable;
    }

    /**
     * Một lớp nội (inner class) để render các hàng với màu xen kẽ (chẵn/lẻ)
     */
    private static class EvenOddRenderer extends DefaultTableCellRenderer {

        private final Color ODD_ROW_COLOR = new Color(0xF2F2F2); // Màu xám rất nhạt
        private final Color EVEN_ROW_COLOR = Color.WHITE;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {

            // Lấy component mặc định (quan trọng!)
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            // Nếu hàng không được chọn
            if (!isSelected) {
                // Tô màu xen kẽ
                if (row % 2 == 0) {
                    c.setBackground(EVEN_ROW_COLOR);
                } else {
                    c.setBackground(ODD_ROW_COLOR);
                }
                // Đảm bảo màu chữ là màu đen (hoặc màu chữ mặc định của bảng)
                c.setForeground(table.getForeground());
            } else {
                // Nếu hàng được chọn, sử dụng màu lựa chọn của bảng
                c.setBackground(table.getSelectionBackground());
                c.setForeground(table.getSelectionForeground());
            }

            // Áp dụng lại căn lề đã set ở trên
            // (vì renderer này đè lên renderer căn lề)
            if (column == 0 || (column >= 2 && column <= 4)) {
                setHorizontalAlignment(SwingConstants.CENTER);
            } else {
                setHorizontalAlignment(SwingConstants.LEFT);
            }

            return c;
        }
    }
}