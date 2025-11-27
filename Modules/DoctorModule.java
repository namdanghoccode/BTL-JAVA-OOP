package Java_project.Modules;

import Java_project.Controller.DoctorPersonalInfoController;
import Java_project.Controller.DoctorUpdateInfoController;
import Java_project.Controller.ReceptionDoctorController;
import Java_project.Pattern.Employee;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.DoctorUserDAO;
import Java_project.View.DoctorPersonalInfoView;
import Java_project.View.DoctorUpdateInfoView;

import javax.swing.*;
import java.util.Map;

public class DoctorModule {

    private final ReceptionDoctorController mainController;
    private final EmployeeDAO employeeDAO;

    // Views
    private DoctorPersonalInfoView personalInfoView;
    private DoctorUpdateInfoView updateInfoView;

    // Controllers
    private DoctorUpdateInfoController updateInfoController;
    private DoctorPersonalInfoController personalInfoController;

    public DoctorModule(ReceptionDoctorController mainController, EmployeeDAO employeeDAO) {
        this.mainController = mainController;
        this.employeeDAO = employeeDAO;
    }

    public void initialize() {
        // 1. Khởi tạo Views
        this.personalInfoView = new DoctorPersonalInfoView();
        this.updateInfoView = new DoctorUpdateInfoView();

        // 2. Khởi tạo Controllers
        this.personalInfoController = new DoctorPersonalInfoController(personalInfoView, employeeDAO, mainController);
        this.updateInfoController = new DoctorUpdateInfoController(updateInfoView, employeeDAO);
    }

    public void registerActions(Map<String, Runnable> actionMap) {

        // --- Action: Personal Info ---
        actionMap.put("Personal Info", () -> personalInfoController.showPersonalInfo());

        // --- Action: Update Personal Info ---
        actionMap.put("Update Personal Info", () -> {
            // [SỬA LẠI] Lấy user từ DoctorUserDAO
            String currentUser = DoctorUserDAO.getCurrentUsername();

            if (validateSession(currentUser)) {
                Employee emp = employeeDAO.getEmployeeByUsername(currentUser);
                if (emp != null) {
                    updateInfoView.setEmployeeData(emp);
                    mainController.switchContentPanel(updateInfoView);
                } else {
                    showError("Không tìm thấy hồ sơ để cập nhật!");
                }
            }
        });
    }

    // Các hàm tiện ích
    private boolean validateSession(String user) {
        if (user == null || user.isEmpty()) {
            JOptionPane.showMessageDialog(mainController.getView().getFrame(), "Phiên đăng nhập hết hạn!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(mainController.getView().getFrame(), msg, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
}