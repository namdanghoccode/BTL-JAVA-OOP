package Java_project.Model;

import Java_project.DatabaseConnector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DoctorUserDAO {
    public boolean validateUser(String username, String pass) {
        String sql = "SELECT * FROM Employee_Account WHERE Username = ? AND Password = ? AND Role = 'Doctor'";
        try(Connection conn = DatabaseConnector.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            // Nếu tìm thấy kết quả, tức là đăng nhập thành công
            if (rs.next()) {
                conn.close();
                return true;
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
