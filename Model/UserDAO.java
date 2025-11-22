package hospital_management.Model;

// SỬA LỖI 1: Đổi import
import hospital_management.DatabaseConnector;

import java.sql.*;

public class UserDAO {
    public boolean validateUser(String username, String password) {
        // Sử dụng try-with-resources để đảm bảo kết nối được đóng
        try (Connection conn = DatabaseConnector.getConnection()) {
            String sqlQuery = "select * from users where username = '"+username+"' and password = '"+password+"' ";

            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(sqlQuery);

            // Nếu resultSet.next() là true, nghĩa là tìm thấy người dùng
            return resultSet.next();

        } catch (SQLException e) {
            e.printStackTrace();
            // Trong trường hợp có lỗi, coi như xác thực thất bại
            return false;
        }
    }
}
