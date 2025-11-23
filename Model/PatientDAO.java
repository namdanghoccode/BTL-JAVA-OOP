package Java_project.Model;

import Java_project.DatabaseConnector;
import Java_project.Pattern.Patient;

import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;

public class PatientDAO {

    /**
     * Lấy tất cả các bệnh nhân (Đã đúng).
     */
    public DefaultTableModel getAllPatients() throws SQLException {
        String sqlQuery = "select * from patient";

        try(Connection conn = DatabaseConnector.getConnection();
            Statement statement = conn.createStatement();
            ResultSet rs = statement.executeQuery(sqlQuery)) {

            return buildTableModel(rs);

        } catch (SQLException e) {
            System.err.println("Lỗi CSDL khi lấy danh sách bệnh nhân: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Phương thức helper để xây dựng TableModel (Đã đúng).
     */
    private DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        ArrayList<String> columnNamesList = new ArrayList<>();
        for (int column = 1; column <= columnCount; column++) {
            columnNamesList.add(metaData.getColumnName(column));
        }
        Object[] columnNames = columnNamesList.toArray();

        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        while (rs.next()) {
            Object[] row = new Object[columnCount];
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                row[columnIndex - 1] = rs.getObject(columnIndex);
            }
            model.addRow(row);
        }
        return model;
    }

    /**
     * SỬA LỖI: Thêm bệnh nhân với đúng tên cột CSDL (PascalCase và RoomNO).
     */
    public boolean addPatient(String firstName, String lastName, Date dateOfBirth, String gender, String phoneNumber, String roomNO, String address, Date registrationDate) {

        // SỬA: Dùng tên cột từ CSDL (khớp với image_12a5e5.png và yêu cầu của bạn)
        String sqlQuery = "INSERT INTO patient (FirstName, LastName, DateOfBirth, Gender, PhoneNumber, RoomNO, Address, RegistrationDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnector.getConnection();
            PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setDate(3, dateOfBirth);
            ps.setString(4, gender);
            ps.setString(5, phoneNumber);
            ps.setString(6, roomNO); // SỬA: Gán giá trị cho RoomNO
            ps.setString(7, address);
            ps.setDate(8, registrationDate);

            int rowAffected = ps.executeUpdate();
            return rowAffected > 0;

        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * SỬA LỖI: Lấy bệnh nhân bằng ID và đọc đúng tên cột (PascalCase).
     */
    public Patient getPatientById(int patientId) {
        // SỬA: Dùng 'PatientId' (khớp với image_12a5e5.png)
        String query = "SELECT * FROM patient WHERE PatientId = ?";
        Patient patient = null;

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, patientId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // SỬA: Lấy dữ liệu bằng tên cột PascalCase
                    String firstName = rs.getString("FirstName");
                    String lastName = rs.getString("LastName");
                    Date dateOfBirth = rs.getDate("DateOfBirth");
                    String gender = rs.getString("Gender");
                    String phoneNumber = rs.getString("PhoneNumber");
                    String address = rs.getString("Address");
                    Date registrationDate = rs.getDate("RegistrationDate");
                    String roomNO = rs.getString("RoomNO"); // SỬA: Lấy RoomNO (theo yêu cầu)

                    // SỬA: Gọi constructor Patient mới (giả định)
                    // (Bạn cần đảm bảo file Patient.java cũng dùng roomNO)
                    patient = new Patient(patientId, firstName, lastName, dateOfBirth, gender, phoneNumber, roomNO, address, registrationDate);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patient;
    }

    /**
     * SỬA LỖI: Cập nhật bệnh nhân với đúng tên cột (PascalCase, RoomNO, PatientId).
     */
    public boolean updatePatient(int patientId, String firstName, String lastName, Date dateOfBirth, String gender, String phoneNumber, String roomNO, String address, Date registrationDate) {

        // SỬA: Cập nhật tất cả các cột PascalCase
        String sqlQuery = "UPDATE patient SET "
                + "FirstName = ?, LastName = ?, DateOfBirth = ?, Gender = ?, "
                + "PhoneNumber = ?, RoomNO = ?, Address = ?, RegistrationDate = ? "
                + "WHERE PatientId = ?"; // SỬA: Dùng PatientId

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setDate(3, dateOfBirth);
            ps.setString(4, gender);
            ps.setString(5, phoneNumber);
            ps.setString(6, roomNO); // SỬA: Dùng roomNO
            ps.setString(7, address);
            ps.setDate(8, registrationDate);
            ps.setInt(9, patientId); // SỬA: Gán PatientId cho mệnh đề WHERE

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * SỬA LỖI: Xóa bệnh nhân bằng 'PatientId'.
     */
    public boolean deletePatient(int patientId) {
        // SỬA: Dùng 'PatientId' (khớp với image_12a5e5.png)
        String query = "DELETE FROM patient WHERE PatientId = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, patientId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Lỗi CSDL khi xóa bệnh nhân: " + e.getMessage());
            return false;
        }
    }
}