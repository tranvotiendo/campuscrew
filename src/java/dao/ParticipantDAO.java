package dao;

import dto.ParticipantDTO;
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
public class ParticipantDAO {

    public List<ParticipantDTO> getParticipantsByActivity(int activityID) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<ParticipantDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("SELECT p.participantID, p.activityID, a.title AS activityTitle, p.studentCode, p.fullName, p.pointsAwarded, p.attended "
                    + "FROM tblActivityParticipants p INNER JOIN tblActivities a ON p.activityID = a.activityID "
                    + "WHERE p.activityID = ? ORDER BY p.participantID DESC");
            p.setInt(1, activityID);
            rs = p.executeQuery();
            while (rs.next()) {
                list.add(new ParticipantDTO(
                        rs.getInt("participantID"),
                        rs.getInt("activityID"),
                        rs.getString("activityTitle"),
                        rs.getString("studentCode"),
                        rs.getString("fullName"),
                        rs.getInt("pointsAwarded"),
                        rs.getBoolean("attended")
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

    public int addParticipant(ParticipantDTO part) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("INSERT INTO tblActivityParticipants (activityID, studentCode, fullName, pointsAwarded, attended) "
                    + "VALUES (?, ?, ?, ?, ?)");
            p.setInt(1, part.getActivityID());
            p.setString(2, part.getStudentCode());
            p.setString(3, part.getFullName());
            p.setInt(4, part.getPointsAwarded());
            p.setBoolean(5, part.isAttended());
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

    public int deleteParticipant(int participantID) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("DELETE FROM tblActivityParticipants WHERE participantID = ?");
            p.setInt(1, participantID);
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
     * Tong hop diem phong trao sinh vien theo hoc ky de CTSV xem & xuat CSV khong can Excel thu cong.
     */
    public List<ParticipantDTO> getStudentMovementSummary(String term) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<ParticipantDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            String sql = "SELECT p.studentCode, MAX(p.fullName) AS fullName, "
                    + "COUNT(DISTINCT p.activityID) AS totalActivities, SUM(p.pointsAwarded) AS totalPoints "
                    + "FROM tblActivityParticipants p "
                    + "INNER JOIN tblActivities a ON p.activityID = a.activityID "
                    + "WHERE p.attended = 1 ";
            if (term != null && !term.trim().isEmpty()) {
                sql += "AND a.term = ? ";
            }
            sql += "GROUP BY p.studentCode ORDER BY totalPoints DESC, p.studentCode ASC";

            p = conn.prepareStatement(sql);
            if (term != null && !term.trim().isEmpty()) {
                p.setString(1, term.trim());
            }
            rs = p.executeQuery();
            while (rs.next()) {
                list.add(new ParticipantDTO(
                        0,
                        rs.getInt("totalActivities"),
                        term != null ? term : "All",
                        rs.getString("studentCode"),
                        rs.getString("fullName"),
                        rs.getInt("totalPoints"),
                        true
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
