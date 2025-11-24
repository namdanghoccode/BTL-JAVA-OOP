package Java_project.Model;

import Java_project.DatabaseConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientUserDAO {

    // Hàm cũ: Kiểm tra đăng nhập
    public boolean validateUser(String username, String password) {
        String sqlQuery = "SELECT * FROM patient_user WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet resultSet = pstmt.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // --- HÀM MỚI: Đăng ký tài khoản ---
    public boolean registerPatient(String username, String password) {
        // Kiểm tra dữ liệu rỗng
        if (username.isEmpty() || password.isEmpty()) return false;

        String sqlQuery = "INSERT INTO patient_user (username, password) VALUES (?, ?)";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0; // Trả về true nếu thêm thành công

        } catch (SQLException e) {
            // Lỗi thường gặp: Trùng tên đăng nhập (nếu cột username là UNIQUE)
            e.printStackTrace();
            return false;
        }
    }
}