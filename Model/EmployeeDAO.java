package Java_project.Model;

import Java_project.DatabaseConnector;
import Java_project.Objects.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.TableModel;
import net.proteanit.sql.DbUtils;

public class EmployeeDAO {

    public EmployeeDAO() {
    }

    // Tải toàn bộ dữ liệu nhân viên
    public TableModel getAllEmployees() {
        TableModel model = null;
        String query = "SELECT ID_Number, Name, Address, Gender, DoB, Position, DeptName, Salary FROM EMPLOYEE_INFOR";

        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            model = DbUtils.resultSetToTableModel(rs);

        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi tải dữ liệu nhân viên: " + e.getMessage());
            e.printStackTrace();
        }
        return model;
    }

    // Lấy ra toàn bộ Danh sách các khoa
    public List<String> getAllDepartmentNames() {
        List<String> deptNames = new ArrayList<>();
        String query = "SELECT DeptName FROM Department ORDER BY DeptName";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                deptNames.add(rs.getString("DeptName"));
            }
        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi tải danh sách phòng ban: " + e.getMessage());
            return new ArrayList<>();
        }
        return deptNames;
    }

    // Thêm nhân viên
    public boolean addEmployee(Employee emp) {
        String sqlInfo = "INSERT INTO EMPLOYEE_INFOR (ID_Number, Name, Address, Gender, DoB, Position, DeptName, Salary) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        String sqlAccount = "INSERT INTO Employee_Account (Username, Password, Emp_ID, Role) VALUES (?, ?, ?, 'Doctor')";

        Connection conn = null;
        PreparedStatement psInfo = null;
        PreparedStatement psAccount = null;

        try {
            conn = DatabaseConnector.getConnection();
            conn.setAutoCommit(false);

            psInfo = conn.prepareStatement(sqlInfo);
            psInfo.setString(1, emp.getId());
            psInfo.setString(2, emp.getName());
            psInfo.setString(3, emp.getAddress());
            psInfo.setString(4, emp.getGender());
            psInfo.setDate(5, emp.getDob());
            psInfo.setString(6, emp.getPosition());
            psInfo.setString(7, emp.getDeptName());
            psInfo.setBigDecimal(8, emp.getSalary());
            psInfo.executeUpdate();

            psAccount = conn.prepareStatement(sqlAccount);
            psAccount.setString(1, emp.getUsername());
            psAccount.setString(2, emp.getPassword());
            psAccount.setString(3, emp.getId());
            psAccount.executeUpdate();

            conn.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi thêm nhân viên: " + e.getMessage());
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return false;
        } finally {
            try {
                if (psInfo != null) psInfo.close();
                if (psAccount != null) psAccount.close();
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Lấy ra thông tin employee bằng ID
    public Employee getEmployeeById(String idNumber) {
        String query = "SELECT ID_Number, Name, Address, Gender, DoB, Position, DeptName, Salary FROM EMPLOYEE_INFOR WHERE ID_Number = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, idNumber);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                            rs.getString("ID_Number"),
                            rs.getString("Name"),
                            rs.getString("Address"),
                            rs.getString("Gender"),
                            rs.getDate("DoB"),
                            rs.getString("Position"),
                            rs.getString("DeptName"),
                            rs.getBigDecimal("Salary"),
                            null,
                            null
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi tìm nhân viên theo ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // Lấy ra thông tin employee bằng Username
    public Employee getEmployeeByUsername(String username) {
        String query = "SELECT i.* FROM EMPLOYEE_INFOR i " +
                "JOIN Employee_Account a ON i.ID_Number = a.Emp_ID " +
                "WHERE a.Username = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                            rs.getString("ID_Number"),
                            rs.getString("Name"),
                            rs.getString("Address"),
                            rs.getString("Gender"),
                            rs.getDate("DoB"),
                            rs.getString("Position"),
                            rs.getString("DeptName"),
                            rs.getBigDecimal("Salary"),
                            username,
                            null
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi tìm nhân viên theo Username: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // Cập nhật thông tin bệnh nhân
    public boolean updateEmployee(Employee employee) {
        String updateSQL = "UPDATE EMPLOYEE_INFOR SET Name=?, Address=?, Gender=?, DoB=?, Position=?, DeptName=?, Salary=? WHERE ID_Number=?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(updateSQL)) {

            pstmt.setString(1, employee.getName());
            pstmt.setString(2, employee.getAddress());
            pstmt.setString(3, employee.getGender());
            pstmt.setDate(4, employee.getDob());
            pstmt.setString(5, employee.getPosition());
            pstmt.setString(6, employee.getDeptName());
            pstmt.setBigDecimal(7, employee.getSalary());
            pstmt.setString(8, employee.getId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi cập nhật nhân viên: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Xóa bệnh nhân bằng ID
    public boolean deleteEmployeeById(String idNumber) {
        String query = "DELETE FROM EMPLOYEE_INFOR WHERE ID_Number = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, idNumber);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi xóa nhân viên: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Xóa liên kết employee và department
    public boolean unlinkEmployeesFromDepartment(String deptName) {
        String sql = "UPDATE EMPLOYEE_INFOR SET DeptName = NULL WHERE DeptName = ?";
        try (java.sql.Connection conn = Java_project.DatabaseConnector.getConnection();
             java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, deptName);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Cập nhật thông tin cá nhân VÀ Mật khẩu (Dành cho Doctor tự sửa)
    public boolean updateEmployeeWithPassword(Employee emp) {
        // 1. SQL cập nhật thông tin cá nhân (Không cho sửa Lương, Chức vụ, Phòng ban)
        String sqlInfo = "UPDATE EMPLOYEE_INFOR SET Name=?, Address=?, Gender=?, DoB=? WHERE ID_Number=?";

        // 2. SQL cập nhật mật khẩu trong bảng tài khoản
        String sqlAccount = "UPDATE Employee_Account SET Password=? WHERE Emp_ID=?";

        Connection conn = null;
        PreparedStatement psInfo = null;
        PreparedStatement psAccount = null;

        try {
            conn = DatabaseConnector.getConnection();
            // Bắt đầu Transaction
            conn.setAutoCommit(false);

            // --- Cập nhật bảng EMPLOYEE_INFOR ---
            psInfo = conn.prepareStatement(sqlInfo);
            psInfo.setString(1, emp.getName());
            psInfo.setString(2, emp.getAddress());
            psInfo.setString(3, emp.getGender());
            psInfo.setDate(4, emp.getDob());
            psInfo.setString(5, emp.getId()); // Điều kiện WHERE
            psInfo.executeUpdate();

            // --- Cập nhật bảng Employee_Account ---
            psAccount = conn.prepareStatement(sqlAccount);
            psAccount.setString(1, emp.getPassword()); // Mật khẩu mới
            psAccount.setString(2, emp.getId());       // Điều kiện WHERE (theo ID nhân viên)
            psAccount.executeUpdate();

            // Lưu thành công
            conn.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi cập nhật thông tin cá nhân: " + e.getMessage());
            e.printStackTrace();
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            return false;
        } finally {
            try {
                if (psInfo != null) psInfo.close();
                if (psAccount != null) psAccount.close();
                if (conn != null) { conn.setAutoCommit(true); conn.close(); }
            } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}