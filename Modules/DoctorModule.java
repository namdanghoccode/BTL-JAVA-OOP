package Java_project.Modules;

import Java_project.Controller.AppointmentDoctorController;
import Java_project.Controller.DoctorPersonalInfoController;
import Java_project.Controller.DoctorUpdateInfoController;
import Java_project.Controller.MainDoctorController;
import Java_project.Model.DoctorUserDAO;
import Java_project.Model.EmployeeDAO;
import Java_project.View.AppointmentDoctorView;
import Java_project.View.DoctorPersonalInfoView;
import Java_project.View.DoctorUpdateInfoView;
import Java_project.Objects.Employee;

import javax.swing.*;
import java.util.Map;

public class DoctorModule {

    // Controller điều phối giao diện Bác sĩ
    private final MainDoctorController mainController;
    // Đối tượng xử lý dữ liệu nhân viên/bác sĩ
    private final EmployeeDAO employeeDAO;

    // Các thành phần View và Controller nội bộ
    private DoctorPersonalInfoView personalInfoView;
    private DoctorUpdateInfoView updateInfoView;
    private DoctorPersonalInfoController personalInfoController;
    private DoctorUpdateInfoController updateInfoController;

    public DoctorModule(MainDoctorController mainController, EmployeeDAO employeeDAO) {
        this.mainController = mainController;
        this.employeeDAO = employeeDAO;
    }

    // Khởi tạo màn hình thông tin cá nhân và cập nhật
    public void initialize() {
        this.personalInfoView = new DoctorPersonalInfoView();
        this.updateInfoView = new DoctorUpdateInfoView();
        this.personalInfoController = new DoctorPersonalInfoController(personalInfoView, employeeDAO, mainController);
        this.updateInfoController = new DoctorUpdateInfoController(updateInfoView, employeeDAO);
    }

    // Gán hành động cho các nút trên menu Bác sĩ
    public void registerActions(Map<String, Runnable> actionMap, MainDoctorController controller) {

        actionMap.put("Personal Info", () -> personalInfoController.showPersonalInfo());

        actionMap.put("Update Personal Info", () -> {
            String currentUser = DoctorUserDAO.getCurrentUsername();
            if (validateSession(currentUser)) {
                Employee emp = employeeDAO.getEmployeeByUsername(currentUser);
                if (emp != null) {
                    updateInfoView.setEmployeeData(emp);
                    controller.switchContentPanel(updateInfoView);
                } else {
                    showError("Không tìm thấy hồ sơ để cập nhật!");
                }
            }
        });

        actionMap.put("Appointment", () -> {
            AppointmentDoctorView appView = new AppointmentDoctorView();
            new AppointmentDoctorController(appView);
            controller.switchContentPanel(appView);
        });
    }

    // Kiểm tra phiên đăng nhập có hợp lệ không
    private boolean validateSession(String user) {
        if (user == null || user.isEmpty()) {
            JOptionPane.showMessageDialog(mainController.getView().getFrame(), "Phiên đăng nhập hết hạn!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    // Hiển thị thông báo lỗi
    private void showError(String msg) {
        JOptionPane.showMessageDialog(mainController.getView().getFrame(), msg, "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
}