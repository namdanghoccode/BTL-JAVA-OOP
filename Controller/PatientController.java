package Java_project.Controller;

// THAY ĐỔI: Import PatientDAO và PatientView
import Java_project.Model.PatientDAO;
import Java_project.View.PatientView;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

// THAY ĐỔI: Tên class
public class PatientController {

    // THAY ĐỔI: Kiểu dữ liệu của view và dao
    private PatientView view;
    private PatientDAO dao;

    // THAY ĐỔI: Constructor
    public PatientController(PatientView view, PatientDAO dao) {
        this.view = view;
        this.dao = dao;
    }

    /**
     * Phương thức public này được ReceptionController gọi
     * khi người dùng nhấn nút "All Patient Info".
     */
    public void loadData() {
        try {
            // 1. Gọi DAO để lấy dữ liệu (đã là TableModel)
            // THAY ĐỔI: Gọi hàm getAllPatients()
            DefaultTableModel model = dao.getAllPatients();

            // 2. Cập nhật model mới cho JTable trong View
            // THAY ĐỔI: Gọi hàm getPatientTable()
            view.getPatientTable().setModel(model);

        } catch (SQLException ex) {
            // 3. Nếu có lỗi, hiển thị thông báo lỗi
            ex.printStackTrace(); // In lỗi ra console để debug
            JOptionPane.showMessageDialog(
                    view, // Hiển thị trên panel của view
                    // THAY ĐỔI: Cập nhật thông báo lỗi
                    "Lỗi khi tải dữ liệu bệnh nhân từ cơ sở dữ liệu:\n" + ex.getMessage(),
                    "Lỗi CSDL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}