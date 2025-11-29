package Java_project.Objects;

import java.sql.Date;

public class Patient {
    // Các thông tin trong hồ sơ bệnh án
    private int patientId;          // Mã hồ sơ bệnh nhân (tự tăng)
    private String firstName;       // Tên
    private String lastName;        // Họ
    private Date dateOfBirth;       // Ngày sinh
    private String gender;          // Giới tính
    private String phoneNumber;     // Số điện thoại
    private String room;            // Số phòng đang nằm (nếu có)
    private String address;         // Địa chỉ nhà
    private Date registrationDate;  // Ngày đăng ký hồ sơ

    // Hàm khởi tạo: Tạo hồ sơ bệnh nhân mới
    public Patient(int patientId, String firstName, String lastName, Date dateOfBirth, String gender, String phoneNumber, String roomNO, String address, Date registrationDate) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.room = roomNO;
        this.address = address;
        this.registrationDate = registrationDate;
    }

    // --- Các hàm Getter: Lấy thông tin hồ sơ ---
    public int getPatientId() { return patientId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Date getDateOfBirth() { return dateOfBirth; }
    public String getGender() { return gender; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getRoom() { return room; }
    public String getAddress() { return address; }
    public Date getRegistrationDate() { return registrationDate; }
}