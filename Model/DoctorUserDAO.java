package Java_project.Model;

import Java_project.DatabaseConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DoctorUserDAO {

    // ==========================================================
    // PHẦN 1: QUẢN LÝ PHIÊN ĐĂNG NHẬP (Session Management)
    // Thay thế hoàn toàn cho file UserSessionModel cũ
    // ==========================================================

    // Biến static để lưu trữ thông tin người đang đăng nhập (như một bộ nhớ chung)
    private static String currentUsername;
    private static String currentRole;

    /**
     * Lưu thông tin người vừa đăng nhập thành công
     */
    public static void setCurrentUser(String username, String role) {
        currentUsername = username;
        currentRole = role;
    }

    /**
     * Lấy tên người đang đăng nhập hiện tại
     */
    public static String getCurrentUsername() {
        return currentUsername;
    }

    /**
     * Xóa thông tin khi đăng xuất
     */
    public static void clearSession() {
        currentUsername = null;
        currentRole = null;
    }

    // ==========================================================
    // PHẦN 2: TƯƠNG TÁC CƠ SỞ DỮ LIỆU (Database Interaction)
    // ==========================================================

    /**
     * Kiểm tra tài khoản và mật khẩu trong Database
     */
    public boolean validateUser(String username, String pass) {
        // Query kiểm tra cả Username, Password và Role phải là Doctor
        String sql = "SELECT * FROM Employee_Account WHERE Username = ? AND Password = ? AND Role = 'Doctor'";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, pass);

            try (ResultSet rs = ps.executeQuery()) {
                // Nếu tìm thấy kết quả -> Đăng nhập thành công
                if (rs.next()) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Lỗi khi kiểm tra đăng nhập Doctor: " + e.getMessage());
        }
        return false;
    }
}