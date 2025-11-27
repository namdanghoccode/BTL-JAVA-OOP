package Java_project.Model;

import Java_project.DatabaseConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScheduleDAO {

    /**
     * 1. Lấy danh sách các ngày trong tuần từ bảng danh mục (Master_Days).
     * Dùng để khởi tạo cấu trúc bảng trên giao diện.
     */
    public List<String> getAllDays() {
        List<String> days = new ArrayList<>();
        String sql = "SELECT DayName FROM Master_Days ORDER BY ID ASC"; // Sắp xếp theo ID (Thứ 2 -> CN)

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                days.add(rs.getString("DayName"));
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách ngày: " + e.getMessage());
            e.printStackTrace();
        }
        return days;
    }

    /**
     * 2. Lấy lịch làm việc hiện tại của một bác sĩ cụ thể.
     * Dùng để đánh dấu tích (✔) vào các ngày bác sĩ đã chọn trước đó.
     * @param doctorId ID của bác sĩ
     * @return Map<Tên ngày, Trạng thái (True/False)>
     */
    public Map<String, Boolean> getSchedule(String doctorId) {
        Map<String, Boolean> scheduleMap = new HashMap<>();
        String sql = "SELECT Day, Is_Available FROM Doctor_Schedule WHERE Doctor_ID = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctorId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String day = rs.getString("Day");
                    boolean isAvailable = rs.getBoolean("Is_Available");
                    scheduleMap.put(day, isAvailable);
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy lịch trình bác sĩ: " + e.getMessage());
            e.printStackTrace();
        }
        return scheduleMap;
    }

    /**
     * 3. Lưu hoặc Cập nhật lịch làm việc của bác sĩ.
     * Sử dụng Transaction để đảm bảo toàn vẹn dữ liệu.
     * @param doctorId ID của bác sĩ
     * @param scheduleMap Map<String, Boolean> (Ngày trong tuần, Trạng thái làm việc)
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean saveDoctorSchedule(String doctorId, Map<String, Boolean> scheduleMap) {
        // Sử dụng cú pháp MySQL: INSERT ... ON DUPLICATE KEY UPDATE
        // Nếu cặp (Doctor_ID, Day) đã có -> Cập nhật Is_Available.
        // Nếu chưa có -> Thêm dòng mới.
        String sql = "INSERT INTO Doctor_Schedule (Doctor_ID, Day, Is_Available) VALUES (?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE Is_Available = VALUES(Is_Available)";

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DatabaseConnector.getConnection();
            conn.setAutoCommit(false); // BẮT ĐẦU GIAO DỊCH (Transaction)

            ps = conn.prepareStatement(sql);

            for (Map.Entry<String, Boolean> entry : scheduleMap.entrySet()) {
                ps.setString(1, doctorId);
                ps.setString(2, entry.getKey()); // Tên ngày (Monday, Tuesday...)
                ps.setBoolean(3, entry.getValue()); // Trạng thái (true/false)
                ps.addBatch(); // Thêm vào hàng đợi xử lý
            }

            ps.executeBatch(); // Thực thi tất cả các lệnh trong hàng đợi
            conn.commit(); // XÁC NHẬN GIAO DỊCH (Lưu vào DB)
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            // Nếu có lỗi, hoàn tác lại mọi thay đổi
            if (conn != null) {
                try {
                    System.err.println("Gặp lỗi, đang rollback...");
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return false;
        } finally {
            // Đóng kết nối thủ công
            try {
                if (ps != null) ps.close();
                if (conn != null) {
                    conn.setAutoCommit(true); // Trả lại trạng thái mặc định
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}