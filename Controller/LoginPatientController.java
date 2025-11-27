package Java_project.Controller;

import Java_project.View.LoginPatientView;
import Java_project.Model.PatientUserDAO;
import Java_project.View.ReceptionPatientView;

public class LoginPatientController extends LoginBaseController {
    private PatientUserDAO patientDAO;

    public LoginPatientController(LoginPatientView view, PatientUserDAO dao) {
        super(view);
        this.patientDAO = dao;
    }

    @Override
    protected boolean performValidation(String username, String password) {
        // Sử dụng PatientUserDAO để kiểm tra đăng nhập
        return patientDAO.validateUser(username, password);
    }

    @Override
    protected void onLoginSuccess() {
        String currentUsername = view.getUsername();
        new ReceptionPatientController(currentUsername);
        view.dispose();
    }
}