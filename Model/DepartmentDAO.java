// TÊN FILE: DepartmentDAO.java
package Java_project.Model;

import Java_project.DatabaseConnector;
import Java_project.Pattern.Department; // Giả sử class Department nằm trong package này

import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {

    // --- LẤY DỮ LIỆU DANH SÁCH ---

    /**
     * Lấy tất cả các phòng ban và trả về dưới dạng DefaultTableModel.
     */
    public DefaultTableModel getAllDepartments() throws SQLException {
        // Lấy tất cả các cột
        String sqlQuery = "SELECT * FROM Department";

        try(Connection conn = DatabaseConnector.getConnection();
            Statement statement = conn.createStatement();
            ResultSet rs = statement.executeQuery(sqlQuery)) {

            return buildTableModel(rs);

        } catch (SQLException e) {
            System.err.println("Lỗi CSDL khi lấy danh sách phòng ban: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Phương thức helper để xây dựng DefaultTableModel từ ResultSet (Tái sử dụng)
     */
    private DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        // 1. Lấy tên các cột
        ArrayList<String> columnNamesList = new ArrayList<>();
        for (int column = 1; column <= columnCount; column++) {
            columnNamesList.add(metaData.getColumnName(column));
        }
        Object[] columnNames = columnNamesList.toArray();

        // 2. Tạo một DefaultTableModel RỖNG
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // 3. Thêm từng hàng dữ liệu
        while (rs.next()) {
            Object[] row = new Object[columnCount];
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                row[columnIndex - 1] = rs.getObject(columnIndex);
            }
            model.addRow(row);
        }
        return model;
    }

    // --- LẤY DỮ LIỆU CHI TIẾT (Đã cập nhật để lấy Department ID) ---

    /**
     * Lấy thông tin phòng ban theo ID phòng ban.
     * @param deptID ID của phòng ban cần tìm
     * @return Đối tượng Department hoặc null nếu không tìm thấy
     */
    public Department getDepartmentByID(int deptID) {
        String query = "SELECT DeptID, DeptName, HeadDoctorName, HeadDoctorID, Location FROM Department WHERE DeptID = ?";
        Department department = null;

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, deptID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Lấy dữ liệu đầy đủ
                    int departmentID = rs.getInt("DeptID");
                    String name = rs.getString("DeptName");
                    String headName = rs.getString("HeadDoctorName");
                    int headID = rs.getInt("HeadDoctorID");
                    String location = rs.getString("Location");

                    // Tạo đối tượng Department
                    department = new Department(departmentID, name, headName, headID, location);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return department;
    }

    // --- THÊM DỮ LIỆU ---

    /**
     * Thêm một phòng ban mới vào CSDL.
     */
    public boolean addDepartment(String deptName, String location) {
        // Sử dụng PreparedStatement
        String sqlQuery = "INSERT INTO Department (DeptName, Location) VALUES (?, ?)";

        try(Connection conn = DatabaseConnector.getConnection();
            PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

            ps.setString(1, deptName);
            ps.setString(2, location);

            int rowAffected = ps.executeUpdate();
            return rowAffected > 0;

        } catch(SQLException e) {
            e.printStackTrace();
            System.err.println("Lỗi CSDL khi thêm phòng ban: " + e.getMessage());
            return false;
        }
    }

    // --- CẬP NHẬT DỮ LIỆU (Đã chuyển sang PreparedStatement) ---

    /**
     * Cập nhật thông tin phòng ban dựa trên Department ID.
     */
    public boolean updateDepartment(int deptID, String deptName, String location) {

        String sqlQuery = "UPDATE Department SET "
                + "DeptName = ?, "
                + "Location = ? "
                + "WHERE DeptID = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

            ps.setString(1, deptName);
            ps.setString(2, location);
            ps.setInt(3, deptID); // WHERE clause

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Lỗi CSDL khi cập nhật phòng ban: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // --- XÓA DỮ LIỆU (Đã chuyển sang PreparedStatement) ---

    /**
     * Xóa một phòng ban khỏi CSDL dựa trên Department ID.
     */
    public boolean deleteDepartment(int deptID) {
        String query = "DELETE FROM Department WHERE DeptID = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, deptID);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Lỗi CSDL khi xóa phòng ban: " + e.getMessage());
            return false;
        }
    }

    // =======================================================
    // == PHƯƠNG THỨC MỚI ĐỂ CẬP NHẬT TRƯỞNG KHOA ==
    // =======================================================
    /**
     * Cập nhật Trưởng khoa (Head Doctor) cho một phòng ban cụ thể.
     * @param deptName Tên phòng ban cần cập nhật (dùng làm khóa)
     * @param doctorId ID của trưởng khoa mới
     * @param doctorName Tên của trưởng khoa mới
     * @return true nếu cập nhật thành công, false nếu thất bại
     */
    public boolean updateHeadDoctor(String deptName, String doctorId, String doctorName) {
        String sqlQuery = "UPDATE Department SET HeadDoctorID = ?, HeadDoctorName = ? WHERE DeptName = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

            // Chuyển đổi HeadDoctorID từ String sang int (hoặc kiểu dữ liệu tương ứng trong DB)
            try {
                // Giả sử HeadDoctorID trong DB là INT và Employee ID cũng là số
                ps.setInt(1, Integer.parseInt(doctorId));
            } catch (NumberFormatException e) {
                // Nếu ID nhân viên là chuỗi (ví dụ: "EMP123") và cột HeadDoctorID là VARCHAR
                // bạn nên dùng: ps.setString(1, doctorId);
                
                System.err.println("Cảnh báo: Không thể chuyển đổi ID " + doctorId + " sang số nguyên. " + e.getMessage());
                // Tạm thời gán là 0 nếu không parse được
                ps.setInt(1, 0); 
            }
            
            ps.setString(2, doctorName);
            ps.setString(3, deptName);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Lỗi CSDL khi cập nhật Head Doctor: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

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
            e.printStackTrace();
        }
        return deptNames;
    }
}