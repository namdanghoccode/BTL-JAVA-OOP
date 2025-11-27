//package Java_project.Model;
//
//import Java_project.DatabaseConnector;
//import Java_project.Pattern.Appointment;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class AppointmentDAO {
//    public List<String> getAllDoctorNames() {
//        List<String> doctors = new ArrayList<>();
//        // Query bảng nhân viên, lấy cột Name
//        String sql = "SELECT Name FROM EMPLOYEE_INFOR WHERE Position LIKE '%Doctor%'";
//
//        try (Connection conn = DatabaseConnector.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery()) {
//
//            while (rs.next()) {
//                doctors.add(rs.getString("Name"));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return doctors;
//    }
//
//    /**
//     * Thêm lịch hẹn mới vào bảng Appointments
//     */
//    public boolean addAppointment(Appointment app) {
//        String sql = "INSERT INTO Appointments " +
//                "(PatientName, PatientPhone, DOB, Age, Symptoms, DoctorName, AppointmentDate, AppointmentTime) " +
//                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
//
//        try (Connection conn = DatabaseConnector.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//
//            ps.setString(1, app.getPatientName());
//            ps.setString(2, app.getPatientPhone());
//
//            // Chuyển đổi java.util.Date hoặc java.sql.Date cho phù hợp
//            ps.setDate(3, app.getDob());
//
//            ps.setInt(4, app.getAge());
//            ps.setString(5, app.getSymptoms());
//            ps.setString(6, app.getDoctorName());
//            ps.setDate(7, app.getAppointmentDate());
//            ps.setString(8, app.getAppointmentTime());
//
//            // Thực thi lệnh insert
//            return ps.executeUpdate() > 0;
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}
