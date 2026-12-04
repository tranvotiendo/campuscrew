package dao;

import dto.ActivityDTO;
import java.sql.Connection;
import java.sql.Date;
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
public class ActivityDAO {

    public List<ActivityDTO> getActivities(String keyword, String term, Integer clubID) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<ActivityDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            StringBuilder sql = new StringBuilder(
                    "SELECT a.activityID, a.title, CONVERT(VARCHAR(10), a.eventDate, 23) AS eventDateStr, "
                    + "RIGHT('0' + CAST(DAY(a.eventDate) AS VARCHAR(2)), 2) AS dayPart, "
                    + "N'THG ' + CAST(MONTH(a.eventDate) AS NVARCHAR(2)) AS monthPart, "
                    + "a.timeRange, a.location, a.clubID, c.clubName, a.roomID, r.roomName, "
                    + "a.status, a.tone, a.evidenceLink, a.ctsvRating, a.ctsvFeedback, a.term "
                    + "FROM tblActivities a "
                    + "INNER JOIN tblClubs c ON a.clubID = c.clubID "
                    + "LEFT JOIN tblRooms r ON a.roomID = r.roomID "
                    + "WHERE 1=1 "
            );
            if (clubID != null) {
                sql.append("AND a.clubID = ? ");
            }
            if (keyword != null && !keyword.trim().isEmpty()) {
                sql.append("AND (a.title LIKE ? OR c.clubName LIKE ? OR a.location LIKE ?) ");
            }
            if (term != null && !term.trim().isEmpty()) {
                sql.append("AND a.term = ? ");
            }
            sql.append("ORDER BY a.eventDate ASC");

            p = conn.prepareStatement(sql.toString());
            int idx = 1;
            if (clubID != null) {
                p.setInt(idx++, clubID);
            }
            if (keyword != null && !keyword.trim().isEmpty()) {
                String kw = "%" + keyword.trim() + "%";
                p.setString(idx++, kw);
                p.setString(idx++, kw);
                p.setString(idx++, kw);
            }
            if (term != null && !term.trim().isEmpty()) {
                p.setString(idx++, term.trim());
            }

            rs = p.executeQuery();
            while (rs.next()) {
                int rawRoom = rs.getInt("roomID");
                Integer roomID = rs.wasNull() ? null : rawRoom;
                list.add(new ActivityDTO(
                        rs.getInt("activityID"),
                        rs.getString("title"),
                        rs.getString("eventDateStr"),
                        rs.getString("dayPart"),
                        rs.getString("monthPart"),
                        rs.getString("timeRange"),
                        rs.getString("location"),
                        rs.getInt("clubID"),
                        rs.getString("clubName"),
                        roomID,
                        rs.getString("roomName"),
                        rs.getString("status"),
                        rs.getString("tone"),
                        rs.getString("evidenceLink"),
                        rs.getInt("ctsvRating"),
                        rs.getString("ctsvFeedback"),
                        rs.getString("term")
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

    public int addActivity(ActivityDTO act) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("INSERT INTO tblActivities (title, eventDate, timeRange, location, clubID, status, tone, term) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
            p.setString(1, act.getTitle());
            p.setDate(2, Date.valueOf(act.getEventDate()));
            p.setString(3, act.getTimeRange());
            p.setString(4, act.getLocation());
            p.setInt(5, act.getClubID());
            p.setString(6, act.getStatus());
            p.setString(7, act.getTone());
            p.setString(8, act.getTerm());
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

    public int approveWithRoom(int activityID, int roomID) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("UPDATE tblActivities SET status = N'Đã xác nhận', tone = 'mint', roomID = ? WHERE activityID = ?");
            p.setInt(1, roomID);
            p.setInt(2, activityID);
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

    public int submitEvidence(int activityID, String evidenceLink) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("UPDATE tblActivities SET evidenceLink = ? WHERE activityID = ?");
            p.setString(1, evidenceLink);
            p.setInt(2, activityID);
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

    public int rateActivity(int activityID, int rating, String feedback) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("UPDATE tblActivities SET ctsvRating = ?, ctsvFeedback = ? WHERE activityID = ?");
            p.setInt(1, rating);
            p.setString(2, feedback);
            p.setInt(3, activityID);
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

    public int deleteActivity(int activityID) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("DELETE FROM tblActivities WHERE activityID = ?");
            p.setInt(1, activityID);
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
