package Java_project.Model;

import Java_project.DatabaseConnector;
import Java_project.Pattern.Appointment;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AppointmentDAO {

    /**
     * Lấy danh sách tên bác sĩ CÓ MẶT trong bảng Doctor_Schedule
     */
    public List<String> getDoctorsByDate(Date dateToCheck) {
        List<String> doctors = new ArrayList<>();

        if (dateToCheck == null) {
            return doctors;
        }

        // BƯỚC 1: Đổi ngày đã chọn ra tên Thứ tiếng Anh (Monday, Tuesday...)
        // Phải dùng Locale.ENGLISH để khớp với dữ liệu 'Monday', 'Tuesday' trong Database
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE", Locale.ENGLISH);
        String dayName = sdf.format(dateToCheck);

        // Debug: In ra để kiểm tra xem nó ra đúng thứ không
        System.out.println("Ngày đã chọn: " + dateToCheck);
        System.out.println("Thứ tương ứng: " + dayName);

        // BƯỚC 2: Query SQL lọc theo cột Day và Is_Available
        String sql = "SELECT DISTINCT e.Name " +
                "FROM EMPLOYEE_INFOR e " +
                "JOIN Doctor_Schedule ds ON e.ID_Number = ds.Doctor_ID " +
                "WHERE ds.Day = ? AND ds.Is_Available = TRUE";
        // Chỉ lấy bác sĩ có lịch VÀ đang rảnh (TRUE)

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Truyền tên thứ (ví dụ: "Thursday") vào dấu ?
            ps.setString(1, dayName);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    doctors.add(rs.getString("Name"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctors;
    }

    /**
     * Thêm lịch hẹn mới vào bảng Appointments
     */
    public boolean addAppointment(Appointment app) {
        // [CẬP NHẬT SQL] Thêm cột PatientUserID
        String sql = "INSERT INTO Appointments " +
                "(PatientUserID, PatientName, PatientPhone, DOB, Age, Symptoms, DoctorName, AppointmentDate, AppointmentTime) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // [THÊM] Set giá trị ID vào dấu hỏi chấm số 1
            ps.setInt(1, app.getPatientId());

            // Các tham số sau lùi lại 1 số thứ tự
            ps.setString(2, app.getPatientName());
            ps.setString(3, app.getPatientPhone());

            if (app.getDob() != null) {
                ps.setDate(4, new java.sql.Date(app.getDob().getTime()));
            } else {
                ps.setDate(4, null);
            }

            ps.setInt(5, app.getAge());
            ps.setString(6, app.getSymptoms());
            ps.setString(7, app.getDoctorName());

            if (app.getAppointmentDate() != null) {
                ps.setDate(8, new java.sql.Date(app.getAppointmentDate().getTime()));
            } else {
                ps.setDate(8, null);
            }

            ps.setString(9, app.getAppointmentTime());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}