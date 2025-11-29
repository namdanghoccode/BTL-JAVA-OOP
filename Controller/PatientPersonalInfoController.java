package Java_project.Controller;

import Java_project.Model.PatientUserDAO;
import Java_project.Objects.PatientUser;
import Java_project.View.PatientPersonalInfoView;

import javax.swing.*;

public class PatientPersonalInfoController {
    // View hiển thị thông tin cá nhân
    private final PatientPersonalInfoView view;
    // DAO truy cập dữ liệu người dùng
    private final PatientUserDAO dao;
    // Username hiện tại
    private final String currentUsername;

    // Lưu trữ ID người dùng để tìm kiếm chính xác
    private int currentUserId = -1;

    public PatientPersonalInfoController(PatientPersonalInfoView view, PatientUserDAO dao, String currentUsername) {
        this.view = view;
        this.dao = dao;
        this.currentUsername = currentUsername;
    }

    // Tải thông tin người dùng từ CSDL và hiển thị lên View
    public void loadData() {
        try {
            PatientUser user;

            if (currentUserId != -1) {
                user = dao.getPatientUserById(currentUserId);
            } else {
                user = dao.getPatientUserByUsername(currentUsername);
            }

            if (user != null) {
                this.currentUserId = user.getId();

                view.setPatientData(
                        user.getUsername(),
                        user.getPassword(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getDateOfBirth(),
                        user.getPhoneNumber()
                );
            } else {
                JOptionPane.showMessageDialog(view,
                        "Không thể tải thông tin người dùng.",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view,
                    "Đã xảy ra lỗi: " + e.getMessage(),
                    "Lỗi Hệ Thống",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}