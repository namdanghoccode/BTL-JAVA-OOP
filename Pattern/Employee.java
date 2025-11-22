// Đặt file này trong package pattern của bạn
package hospital_management.Pattern;

import java.math.BigDecimal;
import java.sql.Date;

/**
 * Class (POJO) để chứa dữ liệu cho một Nhân viên.
 * Tương tự như file Department.java, đây là một Model.
 */
public class Employee {

    // --- Thuộc tính (Dựa trên EmployeeDAO của bạn) ---
    private String idNumber;
    private String name;
    private String address;
    private String gender;
    private Date dob; // Sử dụng java.sql.Date cho ngày sinh
    private String position;
    private String deptName;
    private BigDecimal salary; // Sử dụng BigDecimal cho tiền lương

    /**
     * Constructor đầy đủ tham số
     */
    public Employee(String idNumber, String name, String address, String gender, 
                    Date dob, String position, String deptName, BigDecimal salary) {
        this.idNumber = idNumber;
        this.name = name;
        this.address = address;
        this.gender = gender;
        this.dob = dob;
        this.position = position;
        this.deptName = deptName;
        this.salary = salary;
    }

    // --- Getters ---

    public String getIdNumber() {
        return idNumber;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getGender() {
        return gender;
    }

    public Date getDob() {
        return dob;
    }

    public String getPosition() {
        return position;
    }

    public String getDeptName() {
        return deptName;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    // Bạn có thể thêm setters ở đây nếu cần thay đổi dữ liệu (ví dụ: khi cập nhật)
}