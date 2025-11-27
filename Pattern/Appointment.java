package Java_project.Pattern;

import java.util.Date;

public class Appointment {
    // [THÊM MỚI] ID của tài khoản bệnh nhân đang đặt lịch
    private int patientId;

    private String patientName;
    private String patientPhone;
    private Date dob;
    private int age;
    private String symptoms;
    private String doctorName;
    private Date appointmentDate;
    private String appointmentTime;

    // [CẬP NHẬT] Constructor nhận thêm patientId
    public Appointment(int patientId, String patientName, String patientPhone, Date dob, int age,
                       String symptoms, String doctorName, Date appointmentDate, String appointmentTime) {
        this.patientId = patientId; // Lưu ID
        this.patientName = patientName;
        this.patientPhone = patientPhone;
        this.dob = dob;
        this.age = age;
        this.symptoms = symptoms;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    // [THÊM] Getter
    public int getPatientId() { return patientId; }

    // Các Getters cũ giữ nguyên...
    public String getPatientName() { return patientName; }
    public String getPatientPhone() { return patientPhone; }
    public Date getDob() { return dob; }
    public int getAge() { return age; }
    public String getSymptoms() { return symptoms; }
    public String getDoctorName() { return doctorName; }
    public Date getAppointmentDate() { return appointmentDate; }
    public String getAppointmentTime() { return appointmentTime; }
}