package Java_project.Model;

import Java_project.DatabaseConnector;
import Java_project.Objects.Patient;

import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;

public class PatientDAO {

    // Lấy danh sách tất cả bệnh nhân và trả về dưới dạng TableModel cho JTable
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

    // Hàm hỗ trợ chuyển đổi ResultSet thành DefaultTableModel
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

    // Thêm bệnh nhân mới vào CSDL
    public boolean addPatient(String firstName, String lastName, Date dateOfBirth, String gender, String phoneNumber, String roomNO, String address, Date registrationDate) {
        String sqlQuery = "INSERT INTO patient (FirstName, LastName, DateOfBirth, Gender, PhoneNumber, RoomNO, Address, RegistrationDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnector.getConnection();
            PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setDate(3, dateOfBirth);
            ps.setString(4, gender);
            ps.setString(5, phoneNumber);
            ps.setString(6, roomNO);
            ps.setString(7, address);
            ps.setDate(8, registrationDate);

            int rowAffected = ps.executeUpdate();
            return rowAffected > 0;

        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lấy thông tin chi tiết của một bệnh nhân theo ID
    public Patient getPatientById(int patientId) {
        String query = "SELECT * FROM patient WHERE PatientId = ?";
        Patient patient = null;

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, patientId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String firstName = rs.getString("FirstName");
                    String lastName = rs.getString("LastName");
                    Date dateOfBirth = rs.getDate("DateOfBirth");
                    String gender = rs.getString("Gender");
                    String phoneNumber = rs.getString("PhoneNumber");
                    String address = rs.getString("Address");
                    Date registrationDate = rs.getDate("RegistrationDate");
                    String roomNO = rs.getString("RoomNO");

                    patient = new Patient(patientId, firstName, lastName, dateOfBirth, gender, phoneNumber, roomNO, address, registrationDate);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patient;
    }

    // Cập nhật thông tin bệnh nhân
    public boolean updatePatient(int patientId, String firstName, String lastName, Date dateOfBirth, String gender, String phoneNumber, String roomNO, String address, Date registrationDate) {
        String sqlQuery = "UPDATE patient SET "
                + "FirstName = ?, LastName = ?, DateOfBirth = ?, Gender = ?, "
                + "PhoneNumber = ?, RoomNO = ?, Address = ?, RegistrationDate = ? "
                + "WHERE PatientId = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setDate(3, dateOfBirth);
            ps.setString(4, gender);
            ps.setString(5, phoneNumber);
            ps.setString(6, roomNO);
            ps.setString(7, address);
            ps.setDate(8, registrationDate);
            ps.setInt(9, patientId);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Xóa bệnh nhân khỏi hệ thống
    public boolean deletePatient(int patientId) {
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