package Java_project.Objects;

public class Room {
    // Thông tin chi tiết về phòng bệnh
    private int id;                 // Mã ID trong database
    private String roomNo;          // Số phòng hiển thị (VD: P101)
    private String roomType;        // Loại phòng (VIP, Thường, Hồi sức...)
    private int price;              // Giá phòng 1 ngày
    private int totalBeds;          // Tổng số giường trong phòng
    private int availableBeds;      // Số giường còn trống
    private String status;          // Trạng thái phòng (Đầy/Còn chỗ)

    // Hàm khởi tạo: Tạo đối tượng phòng
    public Room(int id, String roomNo, String roomType, int price, int totalBeds, int availableBeds, String status) {
        this.id = id;
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.price = price;
        this.totalBeds = totalBeds;
        this.availableBeds = availableBeds;
        this.status = status;
    }

    // --- Các hàm Getter: Lấy thông tin phòng ---
    public int getId() { return id; }
    public String getRoomNo() { return roomNo; }
    public String getRoomType() { return roomType; }
    public int getPrice() { return price; }
    public int getTotalBeds() { return totalBeds; }
    public int getAvailableBeds() { return availableBeds; }
    public String getStatus() { return status; }
}