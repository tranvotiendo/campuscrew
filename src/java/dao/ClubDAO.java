package dao;

import dto.ClubDTO;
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
public class ClubDAO {

    public List<ClubDTO> getAllClubs(String keyword) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<ClubDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            String sql = "SELECT clubID, clubName, clubType, eventsCount, membersCount, score, color, status "
                    + "FROM tblClubs ";
            if (keyword != null && !keyword.trim().isEmpty()) {
                sql += "WHERE clubName LIKE ? OR clubType LIKE ? ";
            }
            sql += "ORDER BY score DESC, clubID ASC";
            p = conn.prepareStatement(sql);
            if (keyword != null && !keyword.trim().isEmpty()) {
                String kw = "%" + keyword.trim() + "%";
                p.setString(1, kw);
                p.setString(2, kw);
            }
            rs = p.executeQuery();
            while (rs.next()) {
                list.add(new ClubDTO(
                        rs.getInt("clubID"),
                        rs.getString("clubName"),
                        rs.getString("clubType"),
                        rs.getInt("eventsCount"),
                        rs.getInt("membersCount"),
                        rs.getInt("score"),
                        rs.getString("color"),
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

    public List<ClubDTO> getTop5ActiveClubs() {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<ClubDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("SELECT TOP 5 clubID, clubName, clubType, eventsCount, membersCount, score, color, status "
                    + "FROM tblClubs WHERE status = N'Hoạt động' ORDER BY score DESC, clubID ASC");
            rs = p.executeQuery();
            while (rs.next()) {
                list.add(new ClubDTO(
                        rs.getInt("clubID"),
                        rs.getString("clubName"),
                        rs.getString("clubType"),
                        rs.getInt("eventsCount"),
                        rs.getInt("membersCount"),
                        rs.getInt("score"),
                        rs.getString("color"),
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

    public int addClub(ClubDTO club) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("INSERT INTO tblClubs (clubName, clubType, eventsCount, membersCount, score, color, status) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)");
            p.setString(1, club.getClubName());
            p.setString(2, club.getClubType());
            p.setInt(3, club.getEventsCount());
            p.setInt(4, club.getMembersCount());
            p.setInt(5, club.getScore());
            p.setString(6, club.getColor());
            p.setString(7, club.getStatus());
            result = p.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error accessing database: " + e.getMessage());
        } catch (ClassNotFoundException ex) {
            System.out.println("Database driver not found");
        } finally {
            try {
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
        return result;
    }

    /**
     * Xoa mem: CTSV chi chuyen trang thai (Hoạt động / Tạm ngưng / Ngừng hoạt động), khong xoa cung.
     */
    public int updateClubStatus(int clubID, String status) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("UPDATE tblClubs SET status = ? WHERE clubID = ?");
            p.setString(1, status);
            p.setInt(2, clubID);
            result = p.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error accessing database: " + e.getMessage());
        } catch (ClassNotFoundException ex) {
            System.out.println("Database driver not found");
        } finally {
            try {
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
        return result;
    }
}
