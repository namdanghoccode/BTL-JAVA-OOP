package Java_project.Controller;

import Java_project.Model.PatientUserDAO;
import Java_project.Pattern.PatientUser;
import Java_project.View.UpdatePersonalInfoView;

import javax.swing.*;
import java.sql.Date;

public class UpdatePersonalInfoController {
    private final UpdatePersonalInfoView view;
    private final PatientUserDAO dao;
    private final String currentUsername;
    private PatientUser currentUser;

    // Biến lưu hành động cần thực hiện khi update thành công
    private final Runnable onUpdateSuccess;

    public UpdatePersonalInfoController(UpdatePersonalInfoView view, PatientUserDAO dao, String currentUsername, Runnable onUpdateSuccess) {
        this.view = view;
        this.dao = dao;
        this.currentUsername = currentUsername;
        this.onUpdateSuccess = onUpdateSuccess;

        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveChanges());
        view.getCancelButton().addActionListener(e -> loadData());
    }

    /**
     * SỬA ĐỔI QUAN TRỌNG: Ưu tiên dùng ID để tải lại dữ liệu
     */
    public void loadData() {
        try {
            // LOGIC MỚI:
            // Nếu currentUser != null nghĩa là đã load ít nhất 1 lần.
            // Lúc này ta dùng ID để tìm lại user (vì ID không bao giờ đổi).
            if (this.currentUser != null) {
                this.currentUser = dao.getPatientUserById(this.currentUser.getId());
            } else {
                // Lần đầu tiên chưa có ID thì dùng username ban đầu
                this.currentUser = dao.getPatientUserByUsername(currentUsername);
            }

            if (currentUser != null) {
                view.setPatientData(
                        currentUser.getUsername(),
                        currentUser.getPassword(),
                        currentUser.getFirstName(),
                        currentUser.getLastName(),
                        currentUser.getDateOfBirth(),
                        currentUser.getPhoneNumber()
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveChanges() {
        if (currentUser == null) return;

        try {
            // 1. Lấy dữ liệu từ View
            String newUsername = view.getUsername();
            String newPass = view.getPassword();
            String fName = view.getFirstName();
            String lName = view.getLastName();
            String dobStr = view.getDob();
            String phone = view.getPhone();

            // 2. Validate
            if (newUsername.isEmpty() || newPass.isEmpty() || fName.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Username, Password and Name cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Date dob = null;
            try {
                dob = Date.valueOf(dobStr);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(view, "Invalid Date Format (Use YYYY-MM-DD)", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 3. Gọi DAO Update
            boolean success = dao.updatePatientUser(
                    currentUser.getId(),
                    newUsername, newPass, fName, lName, dob, phone
            );

            if (success) {
                JOptionPane.showMessageDialog(view, "Information updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Reload lại dữ liệu (lúc này hàm loadData sẽ dùng ID để tìm username mới)
                loadData();

                // Gọi callback để báo cho bên ngoài (PersonalInfoView) cập nhật theo
                if (onUpdateSuccess != null) {
                    onUpdateSuccess.run();
                }

            } else {
                JOptionPane.showMessageDialog(view, "Update failed. Username might already exist.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}