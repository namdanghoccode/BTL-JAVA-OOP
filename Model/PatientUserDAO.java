package Java_project.Model;

import Java_project.DatabaseConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date; // Import thêm Date

public class PatientUserDAO {

    // Hàm kiểm tra đăng nhập (Giữ nguyên)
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

    // --- HÀM MỚI: Đăng ký với đầy đủ thông tin ---
    public boolean registerPatient(String username, String password, String fName, String lName, Date dob, String phone) {
        // Kiểm tra dữ liệu rỗng cơ bản
        if (username.isEmpty() || password.isEmpty()) return false;

        // SQL Insert đầy đủ 6 trường
        String sqlQuery = "INSERT INTO patient_user (username, password, FirstName, LastName, DateOfBirth, PhoneNumber) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, fName);
            pstmt.setString(4, lName);
            pstmt.setDate(5, dob);      // java.sql.Date
            pstmt.setString(6, phone);

            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}