package Java_project.Model;

import Java_project.DatabaseConnector; // Đảm bảo class này tồn tại và đúng tên
import Java_project.Pattern.Room;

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

    public Room getRoomByNumber(String roomNo) {
        String query = "SELECT * FROM room WHERE RoomNo = ?";
        Room room = null;

        // Giả sử bạn có một lớp DBConnection để lấy kết nối
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, roomNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Lấy dữ liệu từ CSDL
                    int id = rs.getInt("ID"); // Tên cột ID của bạn
                    String type = rs.getString("RoomType");
                    int price = rs.getInt("PricePerDay");
                    int totalBeds = rs.getInt("TotalBeds");
                    int availableBeds = rs.getInt("AvailableBeds");
                    String status = rs.getString("Status");

                    // Tạo đối tượng Room
                    room = new Room(id, roomNo, type, price, totalBeds, availableBeds, status);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return room;
    }

    public boolean updateRoom(String roomNO, String roomType, int price, int totalBeds, int availableBeds) {

        // Cảnh báo: Sử dụng Statement thay vì PreparedStatement là không an toàn!
        String sqlQuery = "UPDATE Room SET "
                + "RoomType = '" + roomType + "', "
                + "PricePerDay = " + price + ", "
                + "TotalBeds = " + totalBeds + ", "
                + "AvailableBeds = " + availableBeds + " "
                + "WHERE RoomNO = '" + roomNO + "'";

        // In ra để debug
        System.out.println("Executing SQL: " + sqlQuery);

        try (Connection conn = DatabaseConnector.getConnection();
             Statement stmt = conn.createStatement()) {

            int rowsAffected = stmt.executeUpdate(sqlQuery);

            // rowsAffected > 0 có nghĩa là đã tìm thấy và cập nhật 1 hàng
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteRoom(String roomNo) {
        // Câu lệnh SQL với tham số (dấu '?')
        String query = "DELETE FROM room WHERE RoomNo = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            // Gán giá trị 'roomNo' vào dấu '?' đầu tiên một cách an toàn
            ps.setString(1, roomNo);

            // executeUpdate() trả về số hàng bị ảnh hưởng
            int rowsAffected = ps.executeUpdate();

            // Nếu có ít nhất 1 hàng bị ảnh hưởng (bị xóa) -> thành công
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            // In lỗi ra console để debug
            System.err.println("Lỗi CSDL khi xóa phòng: " + e.getMessage());
            return false;
        }
    }
}