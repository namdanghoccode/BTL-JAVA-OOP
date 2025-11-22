package hospital_management.Pattern;

// Class để chứa dữ liệu Phòng Ban
public class Department {
    // Thuộc tính
    private int deptID;
    private String deptName;
    private String headDoctorName;
    private int headDoctorID;
    private String location;

    /**
     * Constructor đầy đủ tham số
     */
    public Department(int deptID, String deptName, String headDoctorName, int headDoctorID, String location) {
        this.deptID = deptID;
        this.deptName = deptName;
        this.headDoctorName = headDoctorName;
        this.headDoctorID = headDoctorID;
        this.location = location;
    }

    // Getters
    public int getDeptID() {
        return deptID;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getHeadDoctorName() {
        return headDoctorName;
    }

    public int getHeadDoctorID() {
        return headDoctorID;
    }

    public String getLocation() {
        return location;
    }

    // Tùy chọn: Bạn có thể thêm setters ở đây nếu cần thay đổi dữ liệu đối tượng sau khi khởi tạo.
}