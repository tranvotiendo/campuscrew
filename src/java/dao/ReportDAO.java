package dao;

import dto.ReportDTO;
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
public class ReportDAO {

    public List<ReportDTO> getReportsByTerm(String term) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<ReportDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            String sql = "SELECT r.reportID, r.clubID, c.clubName, c.clubType, c.color, r.term, "
                    + "r.activitiesDone, r.reportsApproved, r.trainingPoints, r.kpiStatus "
                    + "FROM tblReports r INNER JOIN tblClubs c ON r.clubID = c.clubID ";
            if (term != null && !term.trim().isEmpty()) {
                sql += "WHERE r.term = ? ";
            }
            sql += "ORDER BY r.trainingPoints DESC";
            p = conn.prepareStatement(sql);
            if (term != null && !term.trim().isEmpty()) {
                p.setString(1, term.trim());
            }
            rs = p.executeQuery();
            while (rs.next()) {
                ReportDTO r = new ReportDTO(
                        rs.getInt("reportID"),
                        rs.getInt("clubID"),
                        rs.getString("clubName"),
                        rs.getString("clubType"),
                        rs.getString("color"),
                        rs.getString("term"),
                        rs.getInt("activitiesDone"),
                        rs.getInt("reportsApproved"),
                        rs.getInt("trainingPoints"),
                        rs.getString("kpiStatus")
                );
                list.add(r);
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
