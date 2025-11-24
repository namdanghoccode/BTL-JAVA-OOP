package Java_project.Controller;

import Java_project.View.LoginPatientView; // Hoặc LoginAdminView đều được vì kế thừa
import Java_project.Model.PatientUserDAO;
import javax.swing.JOptionPane;

public class LoginPatientController extends LoginBaseController {
    private PatientUserDAO patientDAO;

    // Lưu ý: Tham số đầu vào là LoginPatientView
    public LoginPatientController(LoginPatientView view, PatientUserDAO dao) {
        super(view);
        this.patientDAO = dao;
    }

    @Override
    protected boolean performValidation(String username, String password) {
        // Sử dụng PatientUserDAO
        return patientDAO.validateUser(username, password);
    }

    @Override
    protected void onLoginSuccess() {
        // Hiện tại chưa có màn hình Patient, hiện thông báo tạm
        // Sau này bạn sẽ thay dòng này bằng: new PatientDashboardController();
        JOptionPane.showMessageDialog(null, "Chào mừng bệnh nhân đến với hệ thống!");
    }
}
