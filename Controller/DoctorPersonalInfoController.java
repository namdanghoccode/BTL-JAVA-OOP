package Java_project.Controller;

import Java_project.Pattern.Employee;
import Java_project.Model.EmployeeDAO;
// [SỬA LẠI] Import DoctorUserDAO thay vì UserSessionModel
import Java_project.Model.DoctorUserDAO;
import Java_project.View.DoctorPersonalInfoView;

import javax.swing.*;

public class DoctorPersonalInfoController {

    private final DoctorPersonalInfoView view;
    private final EmployeeDAO dao;
    private final ReceptionDoctorController mainController;

    public DoctorPersonalInfoController(DoctorPersonalInfoView view, EmployeeDAO dao, ReceptionDoctorController mainController) {
        this.view = view;
        this.dao = dao;
        this.mainController = mainController;
    }

    /**
     * Hàm xử lý chính: Lấy dữ liệu và hiển thị
     */
    public void showPersonalInfo() {
        // 1. [SỬA QUAN TRỌNG] Lấy user hiện tại từ DoctorUserDAO (thay vì UserSessionModel)
        String currentUser = DoctorUserDAO.getCurrentUsername();

        if (currentUser == null || currentUser.isEmpty()) {
            JOptionPane.showMessageDialog(mainController.getView().getFrame(),
                    "Phiên đăng nhập hết hạn! Vui lòng đăng nhập lại.",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2. Gọi DAO lấy thông tin
        Employee emp = dao.getEmployeeByUsername(currentUser);

        if (emp != null) {
            // 3. Đổ dữ liệu vào View
            view.setEmployeeData(emp);

            // 4. Yêu cầu MainController hiển thị View này lên
            mainController.switchContentPanel(view);
        } else {
            JOptionPane.showMessageDialog(mainController.getView().getFrame(),
                    "Không tìm thấy hồ sơ nhân viên!",
                    "Lỗi Dữ Liệu", JOptionPane.ERROR_MESSAGE);
        }
    }
}