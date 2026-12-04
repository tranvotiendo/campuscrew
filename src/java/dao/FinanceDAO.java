package dao;

import dto.FinanceDTO;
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
public class FinanceDAO {

    public List<FinanceDTO> getAllFinance(String txType, Integer clubID) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<FinanceDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            StringBuilder sql = new StringBuilder(
                    "SELECT f.financeID, f.clubID, c.clubName, f.title, f.category, f.amount, f.txType, "
                    + "CONVERT(VARCHAR(10), f.txDate, 23) AS txDateStr, f.status "
                    + "FROM tblFinance f INNER JOIN tblClubs c ON f.clubID = c.clubID WHERE 1=1 "
            );
            if (clubID != null) {
                sql.append("AND f.clubID = ? ");
            }
            if (txType != null && !txType.trim().isEmpty()) {
                sql.append("AND f.txType = ? ");
            }
            sql.append("ORDER BY f.txDate DESC, f.financeID DESC");

            p = conn.prepareStatement(sql.toString());
            int idx = 1;
            if (clubID != null) {
                p.setInt(idx++, clubID);
            }
            if (txType != null && !txType.trim().isEmpty()) {
                p.setString(idx++, txType.trim());
            }

            rs = p.executeQuery();
            while (rs.next()) {
                list.add(new FinanceDTO(
                        rs.getInt("financeID"),
                        rs.getInt("clubID"),
                        rs.getString("clubName"),
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getLong("amount"),
                        rs.getString("txType"),
                        rs.getString("txDateStr"),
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

    public int addFinance(FinanceDTO f) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("INSERT INTO tblFinance (clubID, title, category, amount, txType, txDate, status) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)");
            p.setInt(1, f.getClubID());
            p.setString(2, f.getTitle());
            p.setString(3, f.getCategory());
            p.setLong(4, f.getAmount());
            p.setString(5, f.getTxType());
            p.setDate(6, Date.valueOf(f.getTxDate()));
            p.setString(7, f.getStatus());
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

    public int deleteFinance(int financeID) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("DELETE FROM tblFinance WHERE financeID = ?");
            p.setInt(1, financeID);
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
