package Java_project.View;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class PatientView extends JPanel {

    private JTable patientTable; // Đổi tên từ roomTable
    private JScrollPane scrollPane;

    public PatientView() {
        // 1. Thiết lập layout và background (GIỮ NGUYÊN)
        setLayout(new GridBagLayout());
        setBackground(new Color(0x5A9B9B)); // Màu 0x5A9B9B
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 2. Tạo Bảng (JTable) và JScrollPane
        // Khởi tạo JTable với các cột của Patient
        patientTable = new JTable(new DefaultTableModel(
                new Object[][] {},
                // THAY ĐỔI: Cập nhật tên cột cho Patient
                new String[] {"patient_id", "first_name", "last_name", "date_of_birth", "gender", "phone_number", "room", "address", "registration_date"}
        ){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        // 3. TÙY CHỈNH LÀM ĐẸP BẢNG
        styleTable(); // Giữ nguyên hàm style

        // Đặt JTable vào một JScrollPane
        scrollPane = new JScrollPane(patientTable); // Dùng patientTable

        // Đặt kích thước mong muốn cho JScrollPane (GIỮ NGUYÊN)
        scrollPane.setPreferredSize(new Dimension(800, 500));

        // 4. Thêm JScrollPane vào PatientView (JPanel chính)
        GridBagConstraints gbc = new GridBagConstraints();
        add(scrollPane, gbc);
    }

    // Làm đẹp cho Table
    private void styleTable() {
        // 1. Làm đẹp Header (Chỉ đổi biến)
        JTableHeader header = patientTable.getTableHeader(); // Đổi biến
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setOpaque(false);
        header.setBackground(new Color(0x004D4D));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);

        // 2. Làm đẹp Nội dung Bảng (Chỉ đổi biến)
        patientTable.setFont(new Font("Segoe UI", Font.PLAIN, 13)); // Đổi biến
        patientTable.setRowHeight(28);
        patientTable.setFillsViewportHeight(true);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.setSelectionBackground(new Color(0x76D7C4));
        patientTable.setSelectionForeground(Color.BLACK);
        patientTable.setShowGrid(true);
        patientTable.setGridColor(Color.LIGHT_GRAY);

        // 3. Canh giữa nội dung một số cột
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // THAY ĐỔI: Căn giữa các cột cho Patient
        patientTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // patient_id
        patientTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); // date_of_birth
        patientTable.getColumnModel().getColumn(4).setCellRenderer(centerRenderer); // gender

        // 4. Thêm màu xen kẽ (Zebra Striping)
        patientTable.setDefaultRenderer(Object.class, new EvenOddRenderer()); // Đổi biến
    }

    // Getters
    public JTable getPatientTable() { // Đổi tên hàm
        return patientTable; // Đổi biến
    }

    // Render các hàng để có màu xem kẽ (GIỮ NGUYÊN)
    private static class EvenOddRenderer extends DefaultTableCellRenderer {

        private final Color ODD_ROW_COLOR = new Color(0xF2F2F2);
        private final Color EVEN_ROW_COLOR = Color.WHITE;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {

            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            if (!isSelected) {
                if (row % 2 == 0) {
                    c.setBackground(EVEN_ROW_COLOR);
                } else {
                    c.setBackground(ODD_ROW_COLOR);
                }
                c.setForeground(table.getForeground());
            } else {
                c.setBackground(table.getSelectionBackground());
                c.setForeground(table.getSelectionForeground());
            }

            // THAY ĐỔI: Áp dụng lại căn lề cho các cột Patient
            // (patient_id, date_of_birth, gender)
            if (column == 0 || column == 3 || column == 4) {
                setHorizontalAlignment(SwingConstants.CENTER);
            } else {
                setHorizontalAlignment(SwingConstants.LEFT);
            }

            return c;
        }
    }
}