package Java_project.Pattern;

import java.sql.Date;

public class Invoice {
    private int patientId;
    private String patientName;
    private String roomNo;
    private Date admissionDate;
    private Date dischargeDate;
    private int pricePerDay;
    private long totalDays;
    private long totalAmount;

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

    // Getters
    public String getPatientName() { return patientName; }
    public String getRoomNo() { return roomNo; }
    public Date getAdmissionDate() { return admissionDate; }
    public Date getDischargeDate() { return dischargeDate; }
    public long getTotalDays() { return totalDays; }
    public long getTotalAmount() { return totalAmount; }
    public int getPatientId() { return patientId; }
}