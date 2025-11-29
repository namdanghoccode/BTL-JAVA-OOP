package Java_project.Controller;

import Java_project.Objects.Employee;
import Java_project.Model.EmployeeDAO;
import Java_project.Model.DoctorUserDAO;
import Java_project.View.DoctorPersonalInfoView;

import javax.swing.*;

public class DoctorPersonalInfoController {

    // View hiển thị thông tin cá nhân bác sĩ
    private final DoctorPersonalInfoView view;
    // Đối tượng truy cập dữ liệu nhân viên
    private final EmployeeDAO dao;
    // Controller chính để điều hướng
    private final MainDoctorController mainController;

    public DoctorPersonalInfoController(DoctorPersonalInfoView view, EmployeeDAO dao, MainDoctorController mainController) {
        this.view = view;
        this.dao = dao;
        this.mainController = mainController;
    }

    // Lấy thông tin bác sĩ đang đăng nhập và hiển thị lên view
    public void showPersonalInfo() {
        String currentUser = DoctorUserDAO.getCurrentUsername();

        if (currentUser == null || currentUser.isEmpty()) {
            JOptionPane.showMessageDialog(mainController.getView().getFrame(),
                    "Phiên đăng nhập hết hạn! Vui lòng đăng nhập lại.",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Employee emp = dao.getEmployeeByUsername(currentUser);

        if (emp != null) {
            view.setEmployeeData(emp);

            mainController.switchContentPanel(view);
        } else {
            JOptionPane.showMessageDialog(mainController.getView().getFrame(),
                    "Không tìm thấy hồ sơ nhân viên!",
                    "Lỗi Dữ Liệu", JOptionPane.ERROR_MESSAGE);
        }
    }
}