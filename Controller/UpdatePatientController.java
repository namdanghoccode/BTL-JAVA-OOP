package Java_project.Controller;

// THAY ĐỔI: Import thêm RoomDAO, RoomController, và Room
import Java_project.Model.PatientDAO;
import Java_project.Model.RoomDAO;
import Java_project.View.UpdatePatientView;
import Java_project.Controller.PatientController;
import Java_project.Controller.RoomController;
import Java_project.Pattern.Room;

import javax.swing.*;
import java.sql.Date;

public class UpdatePatientController {

    // THAY ĐỔI: Thêm các thuộc tính
    private final UpdatePatientView view;
    private final PatientDAO patientDAO;
    private final RoomDAO roomDAO; // Cần để kiểm tra và cập nhật phòng
    private final PatientController patientController;
    private final RoomController roomController; // Cần để làm mới bảng phòng

    /**
     * THAY ĐỔI: Constructor, nhận thêm RoomDAO và RoomController
     */
    public UpdatePatientController(UpdatePatientView view, PatientDAO patientDAO, RoomDAO roomDAO, PatientController patientController, RoomController roomController) {
        this.view = view;
        this.patientDAO = patientDAO;
        this.roomDAO = roomDAO;
        this.patientController = patientController;
        this.roomController = roomController;

        // Gắn các trình lắng nghe
        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> saveUpdatedPatient());
        view.getCancelButton().addActionListener(e -> resetForm());
    }

    /**
     * THAY ĐỔI: Viết lại hoàn toàn logic để xử lý nghiệp vụ đổi phòng
     */
    private void saveUpdatedPatient() {
        try {
            // --- 1. Lấy dữ liệu từ View ---
            int patientId = Integer.parseInt(view.getPatientIdField().getText());
            Date registrationDate = Date.valueOf(view.getRegistrationDateField().getText());
            String firstName = view.getFirstNameField().getText();
            String lastName = view.getLastNameField().getText();
            String dobString = view.getDateOfBirthField().getText();
            String gender = (String) view.getGenderCombo().getSelectedItem();
            String phoneNumber = view.getPhoneNumberField().getText();
            String address = view.getAddressField().getText();

            // Lấy thông tin phòng
            String newRoomNO = view.getRoomField().getText().trim();

            // Giả định UpdatePatientView có hàm getOldRoomNO()
            String oldRoomNO = view.getOldRoomNO();

            // --- 2. Kiểm tra (validate) dữ liệu ---
            if (firstName.trim().isEmpty() || lastName.trim().isEmpty() || newRoomNO.isEmpty()) {
                JOptionPane.showMessageDialog(view, "First Name, Last Name, and Room cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Date dateOfBirth = Date.valueOf(dobString.trim()); // Giả định định dạng đúng

            // --- 3. Xử lý Logic ---
            boolean roomChanged = !newRoomNO.equals(oldRoomNO);
            boolean success;

            if (roomChanged) {
                // Nếu đổi phòng, kiểm tra phòng mới TRƯỚC
                // (Giả định RoomDAO có hàm getRoomByNumber)
                Room newRoom = roomDAO.getRoomByNumber(newRoomNO);
                if (newRoom == null || newRoom.getAvailableBeds() <= 0) {
                    JOptionPane.showMessageDialog(view, "Cannot change room. The new room does not exist or is already full.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Dừng lại
                }
            }

            // 4. Cập nhật Bệnh nhân (với phòng mới)
            success = patientDAO.updatePatient(patientId, firstName, lastName, dateOfBirth, gender, phoneNumber, newRoomNO, address, registrationDate);

            if (success) {
                // 5. Nếu đổi phòng VÀ cập nhật Bệnh nhân thành công -> Cập nhật cả 2 phòng
                if (roomChanged) {
                    // (Giả định RoomDAO có các hàm này)
                    roomDAO.updateRoomOnAdmission(newRoomNO); // Trừ 1 giường phòng mới
                    roomDAO.updateRoomOnDischarge(oldRoomNO); // Cộng 1 giường phòng cũ
                }

                JOptionPane.showMessageDialog(view, "Patient updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // 6. Làm mới cả hai bảng
                patientController.loadData();
                roomController.loadData(); // LÀM MỚI BẢNG ROOM

            } else {
                JOptionPane.showMessageDialog(view, "Update failed. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Đặt lại form về trạng thái ban đầu. (Giữ nguyên)
     */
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