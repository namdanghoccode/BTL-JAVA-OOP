package Java_project.Controller;

import Java_project.Model.PatientDAO;
import Java_project.View.*;
import Java_project.Objects.Patient;

import javax.swing.*;

public class FindForUpdatePatientController {
    // View tìm kiếm bệnh nhân
    private final FindForUpdatePatientView view;
    // Đối tượng truy cập dữ liệu bệnh nhân
    private final PatientDAO dao;
    // Controller chính để điều hướng
    private final MainAdminController mainController;

    public FindForUpdatePatientController(FindForUpdatePatientView view, PatientDAO dao, MainAdminController mainController) {
        this.view = view;
        this.dao = dao;
        this.mainController = mainController;

        attachListeners();
    }

    // Gán sự kiện cho nút tìm kiếm
    private void attachListeners() {
        view.getFindButton().addActionListener(e -> findPatientToUpdate());
    }

    // Tìm kiếm bệnh nhân theo ID và chuyển sang màn hình cập nhật
    private void findPatientToUpdate() {
        int patientId;

        String idString = view.getPatientIdField().getText();

        if (idString == null || idString.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập Patient ID.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            patientId = Integer.parseInt(idString.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Patient ID phải là một con số.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Patient patient = dao.getPatientById(patientId);

        if (patient != null) {
            UpdatePatientView updateView = mainController.getUpdatePatientView();

            updateView.setPatientData(
                    patient.getPatientId(),
                    patient.getFirstName(),
                    patient.getLastName(),
                    patient.getDateOfBirth(),
                    patient.getGender(),
                    patient.getPhoneNumber(),
                    patient.getRoom(),
                    patient.getAddress(),
                    patient.getRegistrationDate()
            );

            mainController.showPanelInContentArea(updateView);

            view.resetForm();

        } else {
            JOptionPane.showMessageDialog(view, "Không tìm thấy bệnh nhân với ID: " + patientId, "Không tìm thấy", JOptionPane.WARNING_MESSAGE);
        }
    }
}