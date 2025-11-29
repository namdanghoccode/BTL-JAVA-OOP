package Java_project.Controller;

import Java_project.Model.DepartmentDAO;
import Java_project.View.DepartmentView;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

public class DepartmentController {
    // View hiển thị danh sách phòng ban
    private DepartmentView view;
    // Đối tượng truy cập dữ liệu phòng ban
    private DepartmentDAO dao;

    public DepartmentController(DepartmentView view, DepartmentDAO dao) {
        this.view = view;
        this.dao = dao;
    }

    // Tải dữ liệu phòng ban từ CSDL lên bảng
    public void loadData() {
        try {
            DefaultTableModel model = dao.getAllDepartments();

            view.getDepartmentTable().setModel(model);

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    view,
                    "Lỗi khi tải dữ liệu Phòng Ban từ cơ sở dữ liệu:\n" + ex.getMessage(),
                    "Lỗi CSDL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}