// TÊN FILE: EmployeeDAO.java
package hospital_management.Model;

import hospital_management.DatabaseConnector;
import hospital_management.Pattern.Employee; 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.math.BigDecimal;
import java.util.ArrayList; 
import java.util.List;
import java.util.HashMap; 
import java.util.Map; 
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
            e.printStackTrace(); 
            return new ArrayList<>(); 
        }
        return deptNames;
    }
    
    /**
     * Thêm nhân viên bằng cách sử dụng đối tượng Employee.
     */
    public boolean addEmployee(Employee employee) {
        String query = "INSERT INTO EMPLOYEE_INFOR (ID_Number, Name, Address, Gender, DoB, Position, DeptName, Salary) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, employee.getIdNumber());
            pstmt.setString(2, employee.getName());
            pstmt.setString(3, employee.getAddress());
            pstmt.setString(4, employee.getGender());
            pstmt.setDate(5, employee.getDob()); 
            pstmt.setString(6, employee.getPosition());
            pstmt.setString(7, employee.getDeptName()); 
            pstmt.setBigDecimal(8, employee.getSalary()); 

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi thêm nhân viên: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Truy vấn nhân viên theo ID và trả về đối tượng Employee.
     */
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
                        rs.getBigDecimal("Salary")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi tìm nhân viên theo ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null; // Trả về null nếu không tìm thấy
    }

    /**
     * Cập nhật thông tin nhân viên bằng đối tượng Employee.
     */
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
            pstmt.setString(8, employee.getIdNumber()); 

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

    // =======================================================
    // == PHƯƠNG THỨC MỚI ĐỂ NGẮT KẾT NỐI EMPLOYEE ==
    // =======================================================
    /**
     * THÊM MỚI: Ngắt kết nối tất cả nhân viên khỏi một phòng ban
     * bằng cách đặt DeptName của họ thành NULL.
     * @param deptName Tên của phòng ban sắp bị xóa.
     * @return true nếu thành công, false nếu có lỗi.
     */
    public boolean unlinkEmployeesFromDepartment(String deptName) {
        String query = "UPDATE EMPLOYEE_INFOR SET DeptName = NULL WHERE DeptName = ?";
        
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, deptName);
            
            // executeUpdate() trả về số hàng bị ảnh hưởng.
            pstmt.executeUpdate(); 
            return true; // Trả về true nếu thực thi không lỗi
            
        } catch (SQLException e) {
            System.err.println("❌ Lỗi SQL khi ngắt kết nối nhân viên: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}