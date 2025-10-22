package Java_project.View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RoomView extends JPanel {

    private JTable roomTable;
    private JScrollPane scrollPane;
    private JButton loadDataButton;

    public RoomView() {
        // 1. Thiết lập layout cho JPanel này
        // Sử dụng BorderLayout (khoảng cách ngang 5, dọc 5)
        setLayout(new BorderLayout(5, 5));

        // Thêm một chút đệm (padding) xung quanh panel
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 3. Tạo Bảng (JTable) và đặt nó vào JScrollPane (vùng CENTER)

        // Khởi tạo JTable với một model rỗng ban đầu
        // để nó hiển thị tiêu đề cột ngay cả khi chưa có dữ liệu.
        roomTable = new JTable(new DefaultTableModel(
                new Object[][] {}, // Không có dữ liệu hàng ban đầu
                new String[] {"ID", "RoomType", "PricePerDay", "TotalBeds", "AvailableBeds", "Status"} // Tiêu đề cột
        ){
            // Ghi đè phương thức này để ngăn người dùng chỉnh sửa
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        roomTable.setFillsViewportHeight(true); // Đảm bảo bảng lấp đầy chiều cao JScrollPane
        roomTable.setRowHeight(25); // (Tùy chọn) Tăng chiều cao hàng cho dễ đọc
        roomTable.getTableHeader().setReorderingAllowed(false); // (Tùy chọn) Không cho kéo thả cột

        // Đặt JTable vào một JScrollPane
        scrollPane = new JScrollPane(roomTable);

        // 4. Thêm các panel con vào RoomView (JPanel chính)
        add(scrollPane, BorderLayout.CENTER);
    }

    // --- GETTERS ---
    // Cung cấp các getter để Controller có thể truy cập và điều khiển

    /**
     * Lấy về đối tượng JTable để Controller có thể cập nhật dữ liệu (model).
     * @return JTable hiển thị danh sách phòng.
     */
    public JTable getRoomTable() {
        return roomTable;
    }

    /**
     * Lấy về nút "Tải danh sách phòng" để Controller có thể gán hành động.
     * @return JButton nút tải dữ liệu.
     */
    public JButton getLoadDataButton() {
        return loadDataButton;
    }
}