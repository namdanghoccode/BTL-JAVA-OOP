package hospital_management.Controller;

import hospital_management.Model.RoomDAO;
import hospital_management.View.RoomView;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

public class RoomController {
    private RoomView view;
    private RoomDAO dao;

    public RoomController(RoomView view, RoomDAO dao) {
        this.view = view;
        this.dao = dao;
    }

    /**
     * Phương thức public này được ReceptionController gọi
     * khi người dùng nhấn nút "All Room Info".
     */
    public void loadData() {
        try {
            // 1. Gọi DAO để lấy dữ liệu (đã là TableModel)
            // (Dựa trên RoomDAO.java bạn cung cấp, phương thức này ném SQLException)
            DefaultTableModel model = dao.getAllRooms();

            // 2. Cập nhật model mới cho JTable trong View
            view.getRoomTable().setModel(model);

        } catch (SQLException ex) {
            // 3. Nếu có lỗi (CSDL sập, sai mật khẩu...),
            // hiển thị thông báo lỗi cho người dùng.
            ex.printStackTrace(); // In lỗi ra console để debug
            JOptionPane.showMessageDialog(
                    view, // Hiển thị trên panel của view
                    "Lỗi khi tải dữ liệu từ cơ sở dữ liệu:\n" + ex.getMessage(),
                    "Lỗi CSDL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}