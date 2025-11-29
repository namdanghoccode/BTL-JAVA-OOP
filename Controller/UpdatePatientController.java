package Java_project.Controller;

import Java_project.Model.PatientDAO;
import Java_project.Model.RoomDAO;
import Java_project.View.UpdatePatientView;
import Java_project.Objects.Room;

import javax.swing.*;
import java.sql.Date;

public class UpdatePatientController {

    // View chứa form cập nhật bệnh nhân
    private final UpdatePatientView view;
    // DAO tương tác dữ liệu bệnh nhân
    private final PatientDAO patientDAO;
    // DAO tương tác dữ liệu phòng (để xử lý đổi phòng)
    private final RoomDAO roomDAO;
    // Controller bệnh nhân để refresh bảng
    private final PatientController patientController;
    // Controller phòng để refresh bảng
    private final RoomController roomController;

    public UpdatePatientController(UpdatePatientView view, PatientDAO patientDAO, RoomDAO roomDAO, PatientController patientController, RoomController roomController) {
        this.view = view;
        this.patientDAO = patientDAO;
        this.roomDAO = roomDAO;
        this.patientController = patientController;
        this.roomController = roomController;

        attachListeners();
    }

    // Gắn sự kiện cho các nút
    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveUpdatedPatient());
        view.getCancelButton().addActionListener(e -> resetForm());
    }

    // Xử lý logic cập nhật bệnh nhân và đổi phòng (nếu có)
    private void saveUpdatedPatient() {
        try {
            // Lấy dữ liệu từ View
            int patientId = Integer.parseInt(view.getPatientIdField().getText());
            Date registrationDate = Date.valueOf(view.getRegistrationDateField().getText());
            String firstName = view.getFirstNameField().getText();
            String lastName = view.getLastNameField().getText();
            String dobString = view.getDateOfBirthField().getText();
            String gender = (String) view.getGenderCombo().getSelectedItem();
            String phoneNumber = view.getPhoneNumberField().getText();
            String address = view.getAddressField().getText();

            String newRoomNO = view.getRoomField().getText().trim();
            String oldRoomNO = view.getOldRoomNO();

            if (firstName.trim().isEmpty() || lastName.trim().isEmpty() || newRoomNO.isEmpty()) {
                JOptionPane.showMessageDialog(view, "First Name, Last Name, and Room cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Date dateOfBirth = Date.valueOf(dobString.trim());

            boolean roomChanged = !newRoomNO.equals(oldRoomNO);
            boolean success;

            if (roomChanged) {
                // Kiểm tra tính khả dụng của phòng mới
                Room newRoom = roomDAO.getRoomByNumber(newRoomNO);
                if (newRoom == null || newRoom.getAvailableBeds() <= 0) {
                    JOptionPane.showMessageDialog(view, "Cannot change room. The new room does not exist or is already full.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Cập nhật thông tin bệnh nhân
            success = patientDAO.updatePatient(patientId, firstName, lastName, dateOfBirth, gender, phoneNumber, newRoomNO, address, registrationDate);

            if (success) {
                // Cập nhật số giường cho cả phòng cũ và mới
                if (roomChanged) {
                    roomDAO.updateRoomOnAdmission(newRoomNO);
                    roomDAO.updateRoomOnDischarge(oldRoomNO);
                }

                JOptionPane.showMessageDialog(view, "Patient updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Làm mới dữ liệu hiển thị
                patientController.loadData();
                roomController.loadData();

            } else {
                JOptionPane.showMessageDialog(view, "Update failed. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    // Reset form về mặc định
    private void resetForm() {
        view.getPatientIdField().setText("Auto create");
        view.getRegistrationDateField().setText("");
        view.getFirstNameField().setText("");
        view.getLastNameField().setText("");
        view.getDateOfBirthField().setText("");
        view.getGenderCombo().setSelectedIndex(0);
        view.getPhoneNumberField().setText("");
        view.getRoomField().setText("");
        view.getAddressField().setText("");
    }
}