package Java_project.Model;

import Java_project.DatabaseConnector;
import Java_project.Pattern.Room;

import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;

public class RoomDAO {

    public DefaultTableModel getAllRooms() throws SQLException {
        String sqlQuery = "select * from room";
        try(Connection conn = DatabaseConnector.getConnection();
            Statement statement = conn.createStatement();
            ResultSet rs = statement.executeQuery(sqlQuery)) {
            return buildTableModel(rs);
        } catch (SQLException e) {
            System.err.println("Lỗi CSDL khi lấy danh sách phòng: " + e.getMessage());
            throw e;
        }
    }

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
     * SỬA LỖI: Bỏ cột Status khỏi câu lệnh INSERT
     */
    public boolean addRoom(int id, String roomNo, String roomType, int price, int totalBeds, int availableBeds, String status) {
        // Status tự động sinh ra, không insert vào
        String sqlQuery = "INSERT INTO room (ID, RoomNO, RoomType, PricePerDay, TotalBeds, AvailableBeds) VALUES (?, ?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnector.getConnection();
            PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

            ps.setInt(1, id);
            ps.setString(2, roomNo);
            ps.setString(3, roomType);
            ps.setInt(4, price);
            ps.setInt(5, totalBeds);
            ps.setInt(6, availableBeds);
            // ps.setString(7, status); // <-- XÓA DÒNG NÀY

            int rowAffected = ps.executeUpdate();
            return rowAffected > 0;

        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Room getRoomByNumber(String roomNo) {
        String query = "SELECT * FROM room WHERE RoomNO = ?";
        Room room = null;
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, roomNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("ID");
                    String type = rs.getString("RoomType");
                    int price = rs.getInt("PricePerDay");
                    int totalBeds = rs.getInt("TotalBeds");
                    int availableBeds = rs.getInt("AvailableBeds");
                    String status = rs.getString("Status");
                    room = new Room(id, roomNo, type, price, totalBeds, availableBeds, status);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return room;
    }

    /**
     * SỬA LỖI: Bỏ cập nhật cột Status (MySQL tự làm)
     */
    public boolean updateRoom(String roomNO, String roomType, int price, int totalBeds, int availableBeds) {
        String sqlQuery = "UPDATE room SET "
                + "RoomType = ?, "
                + "PricePerDay = ?, "
                + "TotalBeds = ?, "
                + "AvailableBeds = ? " // Xóa Status ở đây
                + "WHERE RoomNO = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(sqlQuery)) {

            ps.setString(1, roomType);
            ps.setInt(2, price);
            ps.setInt(3, totalBeds);
            ps.setInt(4, availableBeds);
            ps.setString(5, roomNO);

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteRoom(String roomNo) {
        String query = "DELETE FROM room WHERE RoomNO = ?";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, roomNo);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Lỗi CSDL khi xóa phòng: " + e.getMessage());
            return false;
        }
    }

    /**
     * SỬA LỖI: Chỉ cập nhật AvailableBeds, Status sẽ tự đổi
     */
    public boolean updateRoomOnAdmission(String roomNo) {
        try (Connection conn = DatabaseConnector.getConnection()) {
            Room room = getRoomByNumber(roomNo);

            if (room == null || room.getAvailableBeds() <= 0) {
                return false;
            }

            int newAvailableBeds = room.getAvailableBeds() - 1;

            // SỬA: Bỏ cột Status khỏi câu lệnh UPDATE
            String sqlQuery = "UPDATE room SET AvailableBeds = ? WHERE RoomNO = ?";

            try (PreparedStatement ps = conn.prepareStatement(sqlQuery)) {
                ps.setInt(1, newAvailableBeds);
                ps.setString(2, roomNo); // Đẩy RoomNO lên vị trí số 2

                int rowsAffected = ps.executeUpdate();
                return rowsAffected > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * SỬA LỖI: Chỉ cập nhật AvailableBeds, Status sẽ tự đổi
     */
    public boolean updateRoomOnDischarge(String roomNo) {
        try (Connection conn = DatabaseConnector.getConnection()) {
            Room room = getRoomByNumber(roomNo);

            if (room == null) {
                return false;
            }

            int newAvailableBeds = room.getAvailableBeds() + 1;
            if (newAvailableBeds > room.getTotalBeds()) {
                newAvailableBeds = room.getTotalBeds();
            }

            // SỬA: Bỏ cột Status khỏi câu lệnh UPDATE
            String sqlQuery = "UPDATE room SET AvailableBeds = ? WHERE RoomNO = ?";

            try (PreparedStatement ps = conn.prepareStatement(sqlQuery)) {
                ps.setInt(1, newAvailableBeds);
                ps.setString(2, roomNo); // Đẩy RoomNO lên vị trí số 2

                int rowsAffected = ps.executeUpdate();
                return rowsAffected > 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}