package Java_project.Pattern;

import java.sql.Date;

public class PatientUser {
    // Các thuộc tính khớp với bảng patient_user
    private int id;
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private Date dateOfBirth;
    private String phoneNumber;

    // Constructor
    public PatientUser(int id, String username, String password, String firstName, String lastName, Date dateOfBirth, String phoneNumber) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
    }

    // Các hàm Getters để lấy dữ liệu ra
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Date getDateOfBirth() { return dateOfBirth; }
    public String getPhoneNumber() { return phoneNumber; }

    // (Có thể thêm Setters nếu sau này bạn muốn cập nhật thông tin user)
}