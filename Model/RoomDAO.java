package Java_project.Model;

import Java_project.DatabaseConnector; // Đảm bảo class này tồn tại và đúng tên

import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;

public class RoomDAO {

    /**
     * Lấy tất cả các phòng.
     * THAY ĐỔI: Thêm 'throws SQLException' vào chữ ký phương thức.
     */
    public DefaultTableModel getAllRooms() throws SQLException {
        String sqlQuery = "select * from room";

        // THAY ĐỔI: Đưa Statement và ResultSet vào try-with-resources
        // Điều này đảm bảo conn, statement, và rs luôn được đóng
        try(Connection conn = DatabaseConnector.getConnection();
            Statement statement = conn.createStatement();
            ResultSet rs = statement.executeQuery(sqlQuery)) {

            return buildTableModel(rs); // Gọi phương thức helper

        } catch (SQLException e) {
            System.err.println("Lỗi CSDL khi lấy danh sách phòng: " + e.getMessage());
            // Ném lại lỗi để Controller (lớp gọi) có thể bắt và xử lý
            throw e;
        }
    }

    /**
     * Phương thức helper để xây dựng TableModel (không thay đổi)
     */
    private DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        // 1. Lấy tên các cột (Dùng ArrayList)
        ArrayList<String> columnNamesList = new ArrayList<>();
        for (int column = 1; column <= columnCount; column++) {
            columnNamesList.add(metaData.getColumnName(column));
        }

        // Chuyển ArrayList tên cột thành một mảng Object[]
        Object[] columnNames = columnNamesList.toArray();

        // 2. Tạo một DefaultTableModel RỖNG với tên cột đã lấy
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Không cho phép chỉnh sửa trực tiếp trên bảng
                return false;
            }
        };

        // 3. Lặp qua ResultSet và thêm từng hàng dữ liệu vào model
        while (rs.next()) {
            Object[] row = new Object[columnCount];
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                row[columnIndex - 1] = rs.getObject(columnIndex);
            }
            model.addRow(row);
        }

        // 4. Trả về model đã hoàn chỉnh
        return model;
    }

    // Thêm một bản ghi vào cơ sở dữ liệu
    public boolean addRoom(String roomNo, String roomType, int price, int totalBeds, int availableBeds, String status) {
        try(Connection conn = DatabaseConnector.getConnection()) {
            String sqlQuery = "INSERT INTO Room (RoomNo, RoomType, PricePerDay, TotalBeds, AvailableBeds) VALUES ("
                    + "'" + roomNo + "', "
                    + "'" + roomType + "', "
                    + price + ", "
                    + totalBeds + ", "
                    + availableBeds
                    + ")";

            Statement statement = conn.createStatement();

            int rowAffected = statement.executeUpdate(sqlQuery);

            return rowAffected > 0;

        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}