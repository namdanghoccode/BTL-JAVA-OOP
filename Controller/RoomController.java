package Java_project.Controller;

import Java_project.Model.RoomDAO;
import Java_project.View.RoomView;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

public class RoomController {
    // View hiển thị danh sách phòng
    private RoomView view;
    // DAO truy cập dữ liệu phòng
    private RoomDAO dao;

    public RoomController(RoomView view, RoomDAO dao) {
        this.view = view;
        this.dao = dao;
    }

    // Tải dữ liệu phòng từ CSDL lên bảng
    public void loadData() {
        try {
            DefaultTableModel model = dao.getAllRooms();

            view.getRoomTable().setModel(model);

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    view,
                    "Lỗi khi tải dữ liệu từ cơ sở dữ liệu:\n" + ex.getMessage(),
                    "Lỗi CSDL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}