package Java_project.Model;

import Java_project.DatabaseConnector;
import Java_project.Objects.Appointment;
import net.proteanit.sql.DbUtils;
import javax.swing.table.TableModel;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AppointmentDAO {

    /**
     * Chức năng: Lấy danh sách lịch hẹn để hiển thị lên bảng (JTable) cho Bác sĩ xem.
     * @param doctorName: Tên bác sĩ cần xem lịch.
     * @return TableModel: Dữ liệu đã được định dạng để nạp thẳng vào JTable.
     */
    public TableModel getAppointmentsByDoctor(String doctorName) {
        // sql: Câu lệnh truy vấn lấy thông tin bệnh nhân và giờ hẹn
        String sql = "SELECT PatientName, PatientPhone, DOB, Age, Symptoms, DoctorName, AppointmentDate, AppointmentTime " +
                "FROM Appointments " +
                "WHERE DoctorName = ? " + // Dấu ? là tham số sẽ được điền sau (tránh lỗi SQL Injection)
                "ORDER BY AppointmentDate ASC, AppointmentTime ASC"; // Sắp xếp theo ngày tăng dần

        try (Connection conn = DatabaseConnector.getConnection(); // conn: Kết nối đến CSDL
             PreparedStatement ps = conn.prepareStatement(sql)) { // ps: Đối tượng thực thi câu lệnh SQL

            ps.setString(1, doctorName); // Điền tên bác sĩ vào dấu ? thứ 1

            ResultSet rs = ps.executeQuery(); // rs: Tập kết quả trả về từ Database
            return DbUtils.resultSetToTableModel(rs); // Thư viện DbUtils giúp chuyển ResultSet thành TableModel

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Chức năng: Tìm danh sách các bác sĩ có lịch làm việc vào một ngày cụ thể.
     * @param dateToCheck: Ngày bệnh nhân chọn trên lịch (ví dụ: 2023-11-29).
     * @return List<String>: Danh sách tên các bác sĩ làm việc ngày đó.
     */
    public List<String> getDoctorsByDate(java.sql.Date dateToCheck) {
        List<String> doctors = new ArrayList<>(); // Biến chứa danh sách kết quả

        if (dateToCheck == null) return doctors;

        // sdf: Công cụ định dạng ngày tháng.
        // Chuyển đổi ngày (VD: 2023-11-29) thành Tên thứ tiếng Anh (VD: "Wednesday")
        // Locale.ENGLISH bắt buộc dùng để khớp với dữ liệu "Monday", "Tuesday"... trong Database
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE", Locale.ENGLISH);
        String dayName = sdf.format(dateToCheck);

        // sql: Kết nối bảng Nhân viên (EMPLOYEE_INFOR) với Lịch làm việc (Doctor_Schedule)
        String sql = "SELECT DISTINCT e.Name " +
                "FROM EMPLOYEE_INFOR e " +
                "JOIN Doctor_Schedule ds ON e.ID_Number = ds.Doctor_ID " +
                "WHERE ds.Day = ? AND ds.Is_Available = TRUE"; // Chỉ lấy bác sĩ có đánh dấu TRUE

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dayName); // Điền thứ (VD: Wednesday) vào câu lệnh

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) { // Duyệt qua từng dòng kết quả tìm được
                    doctors.add(rs.getString("Name")); // Lấy cột Name và thêm vào list
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return doctors;
    }

    /**
     * Chức năng: Lưu một lịch hẹn mới vào Database.
     * @param app: Đối tượng chứa toàn bộ thông tin lịch hẹn.
     * @return boolean: true nếu thêm thành công, false nếu thất bại.
     */
    public boolean addAppointment(Appointment app) {
        String sql = "INSERT INTO Appointments " +
                "(PatientUserID, PatientName, PatientPhone, DOB, Age, Symptoms, DoctorName, AppointmentDate, AppointmentTime) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Xử lý ID bệnh nhân (nếu là khách vãng lai thì ID có thể null hoặc 0)
            if (app.getPatientId() > 0) {
                ps.setInt(1, app.getPatientId());
            } else {
                ps.setNull(1, java.sql.Types.INTEGER); // Đặt giá trị NULL trong SQL
            }

            ps.setString(2, app.getPatientName());
            ps.setString(3, app.getPatientPhone());

            // Chuyển đổi java.util.Date (Java) sang java.sql.Date (SQL)
            if (app.getDob() != null) {
                ps.setDate(4, new java.sql.Date(app.getDob().getTime()));
            } else {
                ps.setDate(4, null);
            }

            ps.setInt(5, app.getAge());
            ps.setString(6, app.getSymptoms());
            ps.setString(7, app.getDoctorName());

            // Chuyển đổi ngày hẹn
            if (app.getAppointmentDate() != null) {
                ps.setDate(8, new java.sql.Date(app.getAppointmentDate().getTime()));
            } else {
                ps.setDate(8, null);
            }

            ps.setString(9, app.getAppointmentTime());

            // executeUpdate trả về số dòng bị ảnh hưởng. Nếu > 0 nghĩa là đã thêm thành công.
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}