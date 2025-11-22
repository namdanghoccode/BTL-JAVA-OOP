package hospital_management.Controller;

import hospital_management.Model.DepartmentDAO; // Import DAO mới
import hospital_management.View.DepartmentView; // Import View mới
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

public class DepartmentController {
    private DepartmentView view;
    private DepartmentDAO dao;

    /**
     * Constructor để thiết lập kết nối giữa View và DAO.
     */
    public DepartmentController(DepartmentView view, DepartmentDAO dao) {
        this.view = view;
        this.dao = dao;
    }

    /**
     * Phương thức này được gọi khi cần tải dữ liệu phòng ban lên bảng.
     */
    public void loadData() {
        try {
            // 1. Gọi DAO để lấy dữ liệu (đã là DefaultTableModel)
            DefaultTableModel model = dao.getAllDepartments();

            // 2. Cập nhật model mới cho JTable trong View
            view.getDepartmentTable().setModel(model);

        } catch (SQLException ex) {
            // 3. Xử lý và hiển thị thông báo lỗi CSDL
            ex.printStackTrace(); // In lỗi ra console để debug
            JOptionPane.showMessageDialog(
                    view, // Hiển thị trên panel của view
                    "Lỗi khi tải dữ liệu Phòng Ban từ cơ sở dữ liệu:\n" + ex.getMessage(),
                    "Lỗi CSDL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}