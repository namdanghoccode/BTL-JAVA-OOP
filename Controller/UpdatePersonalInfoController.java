package Java_project.Controller;

import Java_project.Model.PatientUserDAO;
import Java_project.Objects.PatientUser;
import Java_project.View.UpdatePersonalInfoView;

import javax.swing.*;
import java.sql.Date;

public class UpdatePersonalInfoController {
    // View cập nhật thông tin cá nhân
    private final UpdatePersonalInfoView view;
    // DAO tương tác dữ liệu User
    private final PatientUserDAO dao;
    // Username hiện tại
    private final String currentUsername;
    // Đối tượng User hiện tại
    private PatientUser currentUser;

    // Callback thực thi sau khi update thành công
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

    // Tải thông tin User lên form
    public void loadData() {
        try {
            if (this.currentUser != null) {
                // Tải lại theo ID để đảm bảo chính xác
                this.currentUser = dao.getPatientUserById(this.currentUser.getId());
            } else {
                // Lần đầu tải theo username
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

    // Lưu các thay đổi thông tin cá nhân
    private void saveChanges() {
        if (currentUser == null) return;

        try {
            String newUsername = view.getUsername();
            String newPass = view.getPassword();
            String fName = view.getFirstName();
            String lName = view.getLastName();
            String dobStr = view.getDob();
            String phone = view.getPhone();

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

            boolean success = dao.updatePatientUser(
                    currentUser.getId(),
                    newUsername, newPass, fName, lName, dob, phone
            );

            if (success) {
                JOptionPane.showMessageDialog(view, "Information updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                loadData();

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