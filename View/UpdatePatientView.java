package Java_project.View;

import java.sql.Date;

public class UpdatePatientView extends BasePatientForm {

    // THÊM MỚI: Biến để lưu số phòng cũ khi form được tải
    private String oldRoomNO;

    public UpdatePatientView() {
        super("Update Patient Info", "Update");

        registrationDateField.setEnabled(false);
        registrationDateField.setBackground(disabledBgColor);
    }

    /**
     * Gán dữ liệu cho các trường khi tìm thấy bệnh nhân để cập nhật
     */
    public void setPatientData(int patientId, String firstName, String lastName, Date dateOfBirth, String gender, String phoneNumber, String roomNO, String address, Date registrationDate) {

        // THÊM MỚI: Lưu lại số phòng cũ để controller so sánh
        this.oldRoomNO = roomNO;

        patientIdField.setText(String.valueOf(patientId));
        firstNameField.setText(firstName);
        lastNameField.setText(lastName);
        dateOfBirthField.setText(dateOfBirth.toString());
        genderCombo.setSelectedItem(gender);
        phoneNumberField.setText(phoneNumber);
        roomField.setText(roomNO); // 'roomField' là tên biến trong BasePatientForm
        addressField.setText(address);
        registrationDateField.setText(registrationDate.toString());
    }

    // THÊM MỚI: Getter để Controller có thể lấy số phòng cũ
    public String getOldRoomNO() {
        return this.oldRoomNO;
    }
}