package Java_project.Controller;

import Java_project.Model.PatientUserDAO;
import Java_project.Pattern.PatientUser;
import Java_project.View.PatientPersonalInfoView;

import javax.swing.*;

public class PatientPersonalInfoController {
    private final PatientPersonalInfoView view;
    private final PatientUserDAO dao;
    private final String currentUsername;

    // THÊM MỚI: Biến lưu ID để reload dữ liệu chính xác kể cả khi username đổi
    private int currentUserId = -1;

    public PatientPersonalInfoController(PatientPersonalInfoView view, PatientUserDAO dao, String currentUsername) {
        this.view = view;
        this.dao = dao;
        this.currentUsername = currentUsername;
    }

    /**
     * Tải dữ liệu từ CSDL và hiển thị lên View
     */
    public void loadData() {
        try {
            PatientUser user;

            // SỬA ĐỔI QUAN TRỌNG: Ưu tiên dùng ID để tìm
            // Nếu đã từng load (có ID), dùng ID để tìm lại chính xác người dùng đó
            // (Phòng trường hợp họ vừa đổi username ở tab bên kia)
            if (currentUserId != -1) {
                user = dao.getPatientUserById(currentUserId);
            } else {
                // Lần đầu tiên chưa có ID thì dùng username ban đầu
                user = dao.getPatientUserByUsername(currentUsername);
            }

            if (user != null) {
                // Lưu lại ID để dùng cho các lần sau
                this.currentUserId = user.getId();

                // Đổ dữ liệu vào View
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