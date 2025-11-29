package Java_project.Objects;

import java.sql.Date;

public class Invoice {
    // Thông tin định danh
    private int patientId;          // Mã bệnh nhân
    private String patientName;     // Tên bệnh nhân
    private String roomNo;          // Số phòng đã nằm

    // Thông tin thời gian và chi phí
    private Date admissionDate;     // Ngày nhập viện
    private Date dischargeDate;     // Ngày xuất viện
    private int pricePerDay;        // Giá phòng 1 ngày
    private long totalDays;         // Tổng số ngày nằm viện
    private long totalAmount;       // Tổng tiền phải trả (Ngày * Giá)

    // Hàm khởi tạo: Tạo hóa đơn
    public Invoice(int patientId, String patientName, String roomNo, Date admissionDate, Date dischargeDate, int pricePerDay, long totalDays, long totalAmount) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.roomNo = roomNo;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
        this.pricePerDay = pricePerDay;
        this.totalDays = totalDays;
        this.totalAmount = totalAmount;
    }

    // --- Các hàm Getter: Lấy thông tin hóa đơn ---
    public String getPatientName() { return patientName; }
    public String getRoomNo() { return roomNo; }
    public Date getAdmissionDate() { return admissionDate; }
    public Date getDischargeDate() { return dischargeDate; }
    public long getTotalDays() { return totalDays; }
    public long getTotalAmount() { return totalAmount; }
    public int getPatientId() { return patientId; }
}