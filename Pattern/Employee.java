package Java_project.Pattern;

import java.sql.Date;
import java.math.BigDecimal;

public class Employee {
    // 1. Các thuộc tính cơ bản (Khớp với bảng EMPLOYEE_INFOR)
    private String id;
    private String name;
    private String address;
    private String gender;
    private Date dob;           // Ngày sinh
    private String position;    // Chức vụ
    private String deptName;    // Tên phòng ban
    private BigDecimal salary;  // Lương (Dùng BigDecimal để chính xác tiền tệ)

    // 2. [MỚI] Các thuộc tính tài khoản (Để thêm vào bảng Employee_Account)
    private String username;
    private String password;

    // 3. Constructor đầy đủ tham số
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

    // 4. Các hàm Getter (Để lấy dữ liệu ra)
    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getGender() { return gender; }
    public Date getDob() { return dob; }
    public String getPosition() { return position; }
    public String getDeptName() { return deptName; }
    public BigDecimal getSalary() { return salary; }

    // Getter cho tài khoản
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    // 5. Các hàm Setter (Để sửa dữ liệu nếu cần)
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