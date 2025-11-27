package Java_project.Model;

import Java_project.DatabaseConnector;
import Java_project.Pattern.PatientUser;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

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

    // Hàm đăng ký (Giữ nguyên)
    public boolean registerPatient(String username, String password, String fName, String lName, Date dob, String phone) {
        if (username.isEmpty() || password.isEmpty()) return false;

        String sqlQuery = "INSERT INTO patient_user (username, password, FirstName, LastName, DateOfBirth, PhoneNumber) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, fName);
            pstmt.setString(4, lName);
            pstmt.setDate(5, dob);
            pstmt.setString(6, phone);

            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lấy thông tin chi tiết bệnh nhân qua username (Giữ nguyên)
    public PatientUser getPatientUserByUsername(String username) {
        String sqlQuery = "SELECT * FROM patient_user WHERE username = ?";
        PatientUser user = null;

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {

            pstmt.setString(1, username);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    user = new PatientUser(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("FirstName"),
                            rs.getString("LastName"),
                            rs.getDate("DateOfBirth"),
                            rs.getString("PhoneNumber")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    // Cập nhật thông tin người dùng (Giữ nguyên)
    public boolean updatePatientUser(int id, String username, String password, String fName, String lName, Date dob, String phone) {
        String sqlQuery = "UPDATE patient_user SET username = ?, password = ?, FirstName = ?, LastName = ?, DateOfBirth = ?, PhoneNumber = ? WHERE id = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, fName);
            pstmt.setString(4, lName);
            pstmt.setDate(5, dob);
            pstmt.setString(6, phone);
            pstmt.setInt(7, id);

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // --- HÀM MỚI QUAN TRỌNG: Lấy thông tin bằng ID ---
    // Hàm này giúp reload dữ liệu chính xác ngay cả khi username bị đổi
    public PatientUser getPatientUserById(int id) {
        String sqlQuery = "SELECT * FROM patient_user WHERE id = ?";
        PatientUser user = null;

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    user = new PatientUser(
                            rs.getInt("id"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getString("FirstName"),
                            rs.getString("LastName"),
                            rs.getDate("DateOfBirth"),
                            rs.getString("PhoneNumber")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
}