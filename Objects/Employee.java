package Java_project.Objects;

import java.sql.Date;
import java.math.BigDecimal;

public class Employee {
    // --- 1. Thông tin cá nhân cơ bản ---
    private String id;          // Mã nhân viên (CCCD hoặc ID nội bộ)
    private String name;        // Họ và tên
    private String address;     // Địa chỉ
    private String gender;      // Giới tính
    private Date dob;           // Ngày sinh
    private String position;    // Chức vụ (Bác sĩ, Tiếp tân...)
    private String deptName;    // Tên phòng ban đang làm việc
    private BigDecimal salary;  // Mức lương (Dùng BigDecimal để tính tiền chính xác)

    // --- 2. Thông tin tài khoản đăng nhập ---
    private String username;    // Tên đăng nhập
    private String password;    // Mật khẩu

    // Hàm khởi tạo: Tạo đối tượng nhân viên với đầy đủ thông tin cá nhân và tài khoản
    public Employee(String id, String name, String address, String gender, Date dob,
                    String position, String deptName, BigDecimal salary,
                    String username, String password) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.gender = gender;
        this.dob = dob;
        this.position = position;
        this.deptName = deptName;
        this.salary = salary;
        this.username = username;
        this.password = password;
    }

    // --- Các hàm Getter: Lấy dữ liệu ra ---
    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getGender() { return gender; }
    public Date getDob() { return dob; }
    public String getPosition() { return position; }
    public String getDeptName() { return deptName; }
    public BigDecimal getSalary() { return salary; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    // --- Các hàm Setter: Cập nhật dữ liệu lại (khi cần sửa) ---
    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setGender(String gender) { this.gender = gender; }
    public void setDob(Date dob) { this.dob = dob; }
    public void setPosition(String position) { this.position = position; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}