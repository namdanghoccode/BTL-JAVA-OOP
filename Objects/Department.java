package Java_project.Objects;

public class Department {
    // Các thuộc tính lưu trữ thông tin phòng ban
    private int deptID;             // Mã định danh phòng ban
    private String deptName;        // Tên phòng ban (VD: Tim mạch, Cấp cứu)
    private String headDoctorName;  // Tên bác sĩ trưởng khoa
    private int headDoctorID;       // Mã ID của bác sĩ trưởng khoa
    private String location;        // Vị trí (VD: Tầng 3, Khu A)

    // Hàm khởi tạo: Tạo đối tượng phòng ban
    public Department(int deptID, String deptName, String headDoctorName, int headDoctorID, String location) {
        this.deptID = deptID;
        this.deptName = deptName;
        this.headDoctorName = headDoctorName;
        this.headDoctorID = headDoctorID;
        this.location = location;
    }

    // --- Các hàm Getter: Dùng để lấy thông tin phòng ban ---
    public int getDeptID() { return deptID; }
    public String getDeptName() { return deptName; }
    public String getHeadDoctorName() { return headDoctorName; }
    public int getHeadDoctorID() { return headDoctorID; }
    public String getLocation() { return location; }
}