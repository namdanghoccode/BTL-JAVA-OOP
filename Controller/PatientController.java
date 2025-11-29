package Java_project.Controller;

import Java_project.Model.PatientDAO;
import Java_project.View.PatientView;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;

public class PatientController {

    // View hiển thị danh sách bệnh nhân
    private PatientView view;
    // DAO truy cập dữ liệu bệnh nhân
    private PatientDAO dao;

    public PatientController(PatientView view, PatientDAO dao) {
        this.view = view;
        this.dao = dao;
    }

    // Tải dữ liệu bệnh nhân từ CSDL và hiển thị lên bảng
    public void loadData() {
        try {
            DefaultTableModel model = dao.getAllPatients();

            view.getPatientTable().setModel(model);

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    view,
                    "Lỗi khi tải dữ liệu bệnh nhân từ cơ sở dữ liệu:\n" + ex.getMessage(),
                    "Lỗi CSDL",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}