package hospital_management.Pattern;

// Class để chứa dữ liệu phòng
public class Room {
    private int id;
    private String roomNo;
    private String roomType;
    private int price;
    private int totalBeds;
    private int availableBeds;
    private String status;

    // Thêm constructor
    public Room(int id, String roomNo, String roomType, int price, int totalBeds, int availableBeds, String status) {
        this.id = id;
        this.roomNo = roomNo;
        this.roomType = roomType;
        this.price = price;
        this.totalBeds = totalBeds;
        this.availableBeds = availableBeds;
        this.status = status;
    }

    // Getters
    public int getId() { return id; }
    public String getRoomNo() { return roomNo; }
    public String getRoomType() { return roomType; }
    public int getPrice() { return price; }
    public int getTotalBeds() { return totalBeds; }
    public int getAvailableBeds() { return availableBeds; }
    public String getStatus() { return status; }
}