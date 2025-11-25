package Java_project.Model;

import Java_project.DatabaseConnector;
// [QUAN TRỌNG] Sử dụng Entity mới tạo
import Java_project.Model.Employee;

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

    /**
     * Tải toàn bộ dữ liệu nhân viên cho JTable.
     */
    public TableModel getAllEmployees() {
        TableModel model = null;
        // Lấy thông tin cơ bản để hiển thị lên bảng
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

    /**
     * Tải danh sách phòng ban cho JComboBox.
     */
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

    /**
     * [ĐÃ SỬA LẠI] Thêm nhân viên KÈM TÀI KHOẢN (Sử dụng Transaction)
     */
    public boolean addEmployee(Employee emp) {
        // 1. Câu lệnh thêm thông tin cá nhân
        String sqlInfo = "INSERT INTO EMPLOYEE_INFOR (ID_Number, Name, Address, Gender, DoB, Position, DeptName, Salary) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        // 2. Câu lệnh thêm tài khoản (Mặc định Role là Doctor)
        String sqlAccount = "INSERT INTO Employee_Account (Username, Password, Emp_ID, Role) VALUES (?, ?, ?, 'Doctor')";

        Connection conn = null;
        PreparedStatement psInfo = null;
        PreparedStatement psAccount = null;

        try {
            conn = DatabaseConnector.getConnection();

            // --- BẮT ĐẦU TRANSACTION ---
            conn.setAutoCommit(false);

            // Bước 1: Insert vào bảng EMPLOYEE_INFOR
            psInfo = conn.prepareStatement(sqlInfo);
            // Lưu ý: Sử dụng getter của Entity mới (getId, getName...)
            psInfo.setString(1, emp.getId());
            psInfo.setString(2, emp.getName());
            psInfo.setString(3, emp.getAddress());
            psInfo.setString(4, emp.getGender());
            psInfo.setDate(5, emp.getDob());
            psInfo.setString(6, emp.getPosition());
            psInfo.setString(7, emp.getDeptName());
            psInfo.setBigDecimal(8, emp.getSalary());

            psInfo.executeUpdate();

            // Bước 2: Insert vào bảng Employee_Account
            psAccount = conn.prepareStatement(sqlAccount);
            psAccount.setString(1, emp.getUsername());
            psAccount.setString(2, emp.getPassword());
            psAccount.setString(3, emp.getId()); // Liên kết với ID nhân viên

            psAccount.executeUpdate();

            // --- THÀNH CÔNG: LƯU DỮ LIỆU ---
            conn.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi thêm nhân viên: " + e.getMessage());
            e.printStackTrace();

            // --- CÓ LỖI: HOÀN TÁC (ROLLBACK) ---
            if (conn != null) {
                try {
                    System.out.println("⚠️ Đang rollback giao dịch...");
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return false;
        } finally {
            // Đóng kết nối thủ công vì không dùng try-with-resources cho Connection ở đây
            try {
                if (psInfo != null) psInfo.close();
                if (psAccount != null) psAccount.close();
                if (conn != null) {
                    conn.setAutoCommit(true); // Trả lại trạng thái mặc định
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * [ĐÃ CẬP NHẬT] Truy vấn nhân viên theo ID.
     */
    public Employee getEmployeeById(String idNumber) {
        String query = "SELECT ID_Number, Name, Address, Gender, DoB, Position, DeptName, Salary FROM EMPLOYEE_INFOR WHERE ID_Number = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, idNumber);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    // Cập nhật Constructor khớp với file Employee.java mới (10 tham số)
                    // Vì query này chưa lấy username/password, ta tạm truyền null cho 2 tham số cuối
                    return new Employee(
                            rs.getString("ID_Number"),
                            rs.getString("Name"),
                            rs.getString("Address"),
                            rs.getString("Gender"),
                            rs.getDate("DoB"),
                            rs.getString("Position"),
                            rs.getString("DeptName"),
                            rs.getBigDecimal("Salary"),
                            null, // Username (chưa cần lấy ở đây)
                            null  // Password (chưa cần lấy ở đây)
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi tìm nhân viên theo ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * [ĐÃ CẬP NHẬT] Cập nhật thông tin nhân viên.
     */
    public boolean updateEmployee(Employee employee) {
        // Chỉ cập nhật thông tin cá nhân, không cập nhật tài khoản ở đây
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
            pstmt.setString(8, employee.getId()); // Sửa getIdNumber() thành getId()

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi cập nhật nhân viên: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Xóa nhân viên theo ID.
     * (Lưu ý: Do đã thiết lập ON DELETE CASCADE trong SQL,
     * tài khoản bên bảng Employee_Account sẽ tự động bị xóa theo)
     */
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

    /**
     * Ngắt kết nối tất cả nhân viên khỏi một phòng ban.
     */
    public boolean unlinkEmployeesFromDepartment(String deptName) {
        String query = "UPDATE EMPLOYEE_INFOR SET DeptName = NULL WHERE DeptName = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, deptName);
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi ngắt kết nối nhân viên: " + e.getMessage());
            return false;
        }
    }
}