package Java_project.Objects;

import java.sql.Date;

public class PatientUser {
    // Các thông tin tài khoản người dùng
    private int id;                 // Mã ID tài khoản
    private String username;        // Tên đăng nhập
    private String password;        // Mật khẩu

    // Các thông tin cá nhân gắn liền với tài khoản
    private String firstName;       // Tên
    private String lastName;        // Họ
    private Date dateOfBirth;       // Ngày sinh
    private String phoneNumber;     // Số điện thoại

    // Hàm khởi tạo: Tạo đối tượng người dùng
    public PatientUser(int id, String username, String password, String firstName, String lastName, Date dateOfBirth, String phoneNumber) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
    }

    // --- Các hàm Getter: Lấy thông tin tài khoản ---
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Date getDateOfBirth() { return dateOfBirth; }
    public String getPhoneNumber() { return phoneNumber; }
}