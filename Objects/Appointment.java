package Java_project.Objects;

import java.util.Date;

public class Appointment {
    // ID tài khoản của bệnh nhân (để biết ai đặt lịch)
    private int patientId;

    // Các thông tin chi tiết của phiếu đặt lịch
    private String patientName;     // Tên bệnh nhân
    private String patientPhone;    // Số điện thoại liên lạc
    private Date dob;               // Ngày sinh
    private int age;                // Tuổi
    private String symptoms;        // Triệu chứng bệnh
    private String doctorName;      // Tên bác sĩ phụ trách
    private Date appointmentDate;   // Ngày hẹn khám
    private String appointmentTime; // Giờ hẹn khám

    // Hàm khởi tạo: Tạo mới một đối tượng lịch hẹn với đầy đủ thông tin
    public Appointment(int patientId, String patientName, String patientPhone, Date dob, int age,
                       String symptoms, String doctorName, Date appointmentDate, String appointmentTime) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.patientPhone = patientPhone;
        this.dob = dob;
        this.age = age;
        this.symptoms = symptoms;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    // --- Các hàm Getter: Dùng để lấy dữ liệu ra ---
    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public String getPatientPhone() { return patientPhone; }
    public Date getDob() { return dob; }
    public int getAge() { return age; }
    public String getSymptoms() { return symptoms; }
    public String getDoctorName() { return doctorName; }
    public Date getAppointmentDate() { return appointmentDate; }
    public String getAppointmentTime() { return appointmentTime; }
}