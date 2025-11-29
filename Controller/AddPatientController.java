package Java_project.Controller;

import Java_project.Model.PatientDAO;
import Java_project.Model.RoomDAO;
import Java_project.View.AddPatientView;
import javax.swing.*;
import java.sql.Date;

public class AddPatientController {
    private final AddPatientView view;
    private final PatientDAO patientDAO;
    private final RoomDAO roomDAO;
    private final PatientController patientController;
    private final RoomController roomController;

    public AddPatientController(AddPatientView view, PatientDAO patientDAO, RoomDAO roomDAO, PatientController patientController, RoomController roomController) {
        this.view = view;
        this.patientDAO = patientDAO;
        this.roomDAO = roomDAO;
        this.patientController = patientController;
        this.roomController = roomController;

        attachListeners();
    }

    private void attachListeners() {
        view.getSaveButton().addActionListener(e -> savePatient());
        view.getCancelButton().addActionListener(e -> clearForm());
    }

    private void savePatient() {
        try {
            // 1. Lấy dữ liệu từ View
            String firstName = view.getFirstNameField().getText();
            String lastName = view.getLastNameField().getText();
            String dobString = view.getDateOfBirthField().getText();
            String gender = (String) view.getGenderCombo().getSelectedItem();
            String phoneNumber = view.getPhoneNumberField().getText();
            String room = view.getRoomField().getText();
            String address = view.getAddressField().getText();
            Date registrationDate = new Date(System.currentTimeMillis());

            // 2. Validate dữ liệu
            if (firstName.trim().isEmpty() || lastName.trim().isEmpty() || room.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, "First Name, Last Name, and Room cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Date dateOfBirth = Date.valueOf(dobString.trim());

            // 3. Logic: Cập nhật phòng trước khi thêm bệnh nhân
            boolean roomUpdatedSuccessfully = roomDAO.updateRoomOnAdmission(room);

            if (!roomUpdatedSuccessfully) {
                JOptionPane.showMessageDialog(view, "Failed to assign room. The room may not exist or is already full.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 4. Nếu phòng cập nhật thành công, thêm bệnh nhân vào CSDL
            boolean patientAddedSuccessfully = patientDAO.addPatient(firstName, lastName, dateOfBirth, gender, phoneNumber, room, address, registrationDate);

            if (patientAddedSuccessfully) {
                JOptionPane.showMessageDialog(view, "New patient added and room updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();

                // Làm mới cả hai bảng (bệnh nhân và phòng)
                patientController.loadData();
                roomController.loadData();
            } else {
                JOptionPane.showMessageDialog(view, "Failed to add patient after updating room. Please check database consistency.", "Critical Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "An error occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void clearForm() {
        view.getFirstNameField().setText("");
        view.getLastNameField().setText("");
        view.getDateOfBirthField().setText("");
        view.getGenderCombo().setSelectedIndex(0);
        view.getPhoneNumberField().setText("");
        view.getRoomField().setText("");
        view.getAddressField().setText("");
    }
}