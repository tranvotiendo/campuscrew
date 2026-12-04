package dao;

import dto.ApprovalDTO;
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
public class ApprovalDAO {

    public List<ApprovalDTO> getAllApprovals() {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<ApprovalDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("SELECT a.approvalID, a.clubID, c.clubName, a.clubCode, a.requestType, a.submittedAgo, a.status "
                    + "FROM tblApprovals a INNER JOIN tblClubs c ON a.clubID = c.clubID "
                    + "ORDER BY CASE WHEN a.status = N'Chờ duyệt' THEN 0 ELSE 1 END, a.approvalID DESC");
            rs = p.executeQuery();
            while (rs.next()) {
                ApprovalDTO ap = new ApprovalDTO(
                        rs.getInt("approvalID"),
                        rs.getInt("clubID"),
                        rs.getString("clubName"),
                        rs.getString("clubCode"),
                        rs.getString("requestType"),
                        rs.getString("submittedAgo"),
                        rs.getString("status")
                );
                list.add(ap);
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

    public int updateApprovalStatus(int approvalID, String status) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("UPDATE tblApprovals SET status = ? WHERE approvalID = ?");
            p.setString(1, status);
            p.setInt(2, approvalID);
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
