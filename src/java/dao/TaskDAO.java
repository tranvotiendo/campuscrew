package dao;

import dto.TaskDTO;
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
public class TaskDAO {

    public List<TaskDTO> getTasks(Integer clubID) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<TaskDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            String sql = "SELECT taskID, clubID, title, ownerName, dueDateLabel, isUrgent, isDone FROM tblTasks ";
            if (clubID != null) {
                sql += "WHERE clubID = ? ";
            }
            sql += "ORDER BY isDone ASC, taskID DESC";
            p = conn.prepareStatement(sql);
            if (clubID != null) {
                p.setInt(1, clubID);
            }
            rs = p.executeQuery();
            while (rs.next()) {
                list.add(new TaskDTO(
                        rs.getInt("taskID"),
                        rs.getInt("clubID"),
                        rs.getString("title"),
                        rs.getString("ownerName"),
                        rs.getString("dueDateLabel"),
                        rs.getBoolean("isUrgent"),
                        rs.getBoolean("isDone")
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

    public int addTask(TaskDTO task) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("INSERT INTO tblTasks (clubID, title, ownerName, dueDateLabel, isUrgent, isDone) VALUES (?, ?, ?, ?, ?, ?)");
            p.setInt(1, task.getClubID());
            p.setString(2, task.getTitle());
            p.setString(3, task.getOwnerName());
            p.setString(4, task.getDueDateLabel());
            p.setBoolean(5, task.isUrgent());
            p.setBoolean(6, task.isDone());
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

    public int toggleTask(int taskID) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("UPDATE tblTasks SET isDone = CASE WHEN isDone = 1 THEN 0 ELSE 1 END WHERE taskID = ?");
            p.setInt(1, taskID);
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

    public int deleteTask(int taskID) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("DELETE FROM tblTasks WHERE taskID = ?");
            p.setInt(1, taskID);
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
