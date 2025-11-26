package Java_project.Controller;

// THAY ĐỔI: Imports
import Java_project.Model.PatientDAO;
import Java_project.View.*;
import Java_project.Pattern.Patient;

import javax.swing.*;

// THAY ĐỔI: Tên class
public class FindForUpdatePatientController {

    // THAY ĐỔI: Các thuộc tính
    private final FindForUpdatePatientView view;
    private final PatientDAO dao;
    private final ReceptionAdminController mainController; // <-- Vẫn cần Controller chính

    // THAY ĐỔI: Constructor
    public FindForUpdatePatientController(FindForUpdatePatientView view, PatientDAO dao, ReceptionAdminController mainController) {
        this.view = view;
        this.dao = dao;
        this.mainController = mainController;

        // Gắn trình lắng nghe
        attachListeners();
    }

    private void attachListeners() {
        // Gắn hành động cho nút "Tìm"
        // THAY ĐỔI: Gọi hàm findPatientToUpdate
        view.getFindButton().addActionListener(e -> findPatientToUpdate());
    }

    // THAY ĐỔI: Toàn bộ logic hàm tìm kiếm
    private void findPatientToUpdate() {
        int patientId;

        // 1. Lấy Patient ID từ trường văn bản (text field)
        String idString = view.getPatientIdField().getText();

        // 2. Kiểm tra (validate) dữ liệu đầu vào
        if (idString == null || idString.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Vui lòng nhập Patient ID.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2b. Chuyển đổi String sang int
        try {
            patientId = Integer.parseInt(idString.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Patient ID phải là một con số.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Gọi DAO để tìm bệnh nhân
        Patient patient = dao.getPatientById(patientId);

        // 4. Xử lý kết quả
        if (patient != null) {
            // 4a. TÌM THẤY BỆNH NHÂN

            // Lấy UpdatePatientView từ controller chính
            // (Giả định ReceptionController có hàm getUpdatePatientView())
            UpdatePatientView updateView = mainController.getUpdatePatientView();

            // Đổ dữ liệu từ đối tượng 'patient' vào form 'updateView'
            // (Giả định bạn đã tạo hàm này trong UpdatePatientView.java)
            updateView.setPatientData(
                    patient.getPatientId(),
                    patient.getFirstName(),
                    patient.getLastName(),
                    patient.getDateOfBirth(),
                    patient.getGender(),
                    patient.getPhoneNumber(),
                    patient.getRoom(), // Lấy RoomNO
                    patient.getAddress(),
                    patient.getRegistrationDate()
            );

            // Yêu cầu controller chính chuyển đổi panel
            mainController.showPanelInContentArea(updateView);

            // Xóa văn bản (text) trong form tìm kiếm
            view.resetForm();

        } else {
            // 4b. KHÔNG TÌM THẤY BỆNH NHÂN
            JOptionPane.showMessageDialog(view, "Không tìm thấy bệnh nhân với ID: " + patientId, "Không tìm thấy", JOptionPane.WARNING_MESSAGE);
        }
    }
}