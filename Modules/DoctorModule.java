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

// [SỬA] Implement interface IModule với kiểu T là ReceptionDoctorController
public class DoctorModule implements IModule<ReceptionDoctorController> {

    // Giữ lại biến này để dùng trong initialize() hoặc các hàm tiện ích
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

    @Override
    public void initialize() {
        // 1. Khởi tạo Views
        this.personalInfoView = new DoctorPersonalInfoView();
        this.updateInfoView = new DoctorUpdateInfoView();

        // 2. Khởi tạo Controllers
        // Lưu ý: personalInfoController cần mainController, ta lấy từ field đã lưu trong constructor
        this.personalInfoController = new DoctorPersonalInfoController(personalInfoView, employeeDAO, mainController);
        this.updateInfoController = new DoctorUpdateInfoController(updateInfoView, employeeDAO);
    }

    @Override
    // [SỬA] Cập nhật tham số để khớp với Interface IModule
    public void registerActions(Map<String, Runnable> actionMap, ReceptionDoctorController controller) {

        // --- Action: Personal Info ---
        actionMap.put("Personal Info", () -> personalInfoController.showPersonalInfo());

        // --- Action: Update Personal Info ---
        actionMap.put("Update Personal Info", () -> {
            String currentUser = DoctorUserDAO.getCurrentUsername();

            if (validateSession(currentUser)) {
                Employee emp = employeeDAO.getEmployeeByUsername(currentUser);
                if (emp != null) {
                    updateInfoView.setEmployeeData(emp);
                    // Sử dụng biến 'controller' được truyền vào từ tham số (hoặc dùng this.mainController đều được vì chúng là một)
                    controller.switchContentPanel(updateInfoView);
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
