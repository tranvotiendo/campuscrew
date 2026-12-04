package dao;

import dto.RoomDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import utils.DButil;

/**
 *
 * @author tranvotiendo
 */
public class RoomDAO {

    public List<RoomDTO> getAllRooms() {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<RoomDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("SELECT roomID, roomName, building, capacity, status FROM tblRooms ORDER BY roomID ASC");
            rs = p.executeQuery();
            while (rs.next()) {
                list.add(new RoomDTO(
                        rs.getInt("roomID"),
                        rs.getString("roomName"),
                        rs.getString("building"),
                        rs.getInt("capacity"),
                        rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error accessing database: " + e.getMessage());
        } catch (ClassNotFoundException ex) {
            System.out.println("Database driver not found");
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (p != null) {
                    p.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                System.out.println("Error closing resources");
            }
        }
        return list;
    }
}
