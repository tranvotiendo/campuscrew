package dao;

import dto.MemberDTO;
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
public class MemberDAO {

    public List<MemberDTO> getMembers(String keyword, Integer clubID) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        List<MemberDTO> list = new ArrayList<>();

        try {
            conn = DButil.getConnection();
            StringBuilder sql = new StringBuilder(
                    "SELECT m.memberID, m.studentCode, m.fullName, m.email, m.clubID, c.clubName, m.roleName, "
                    + "CONVERT(VARCHAR(10), m.joinDate, 23) AS joinDateStr, m.joinTerm, m.status "
                    + "FROM tblMembers m INNER JOIN tblClubs c ON m.clubID = c.clubID WHERE 1=1 "
            );
            if (clubID != null) {
                sql.append("AND m.clubID = ? ");
            }
            if (keyword != null && !keyword.trim().isEmpty()) {
                sql.append("AND (m.fullName LIKE ? OR m.studentCode LIKE ? OR c.clubName LIKE ?) ");
            }
            sql.append("ORDER BY m.memberID DESC");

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

            rs = p.executeQuery();
            while (rs.next()) {
                list.add(new MemberDTO(
                        rs.getInt("memberID"),
                        rs.getString("studentCode"),
                        rs.getString("fullName"),
                        rs.getString("email"),
                        rs.getInt("clubID"),
                        rs.getString("clubName"),
                        rs.getString("roleName"),
                        rs.getString("joinDateStr"),
                        rs.getString("joinTerm"),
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

    public int addMember(MemberDTO member) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("INSERT INTO tblMembers (studentCode, fullName, email, clubID, roleName, joinDate, joinTerm, status) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
            p.setString(1, member.getStudentCode());
            p.setString(2, member.getFullName());
            p.setString(3, member.getEmail());
            p.setInt(4, member.getClubID());
            p.setString(5, member.getRoleName());
            p.setDate(6, Date.valueOf(member.getJoinDate()));
            p.setString(7, member.getJoinTerm());
            p.setString(8, member.getStatus());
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

    public int deleteMember(int memberID) {
        Connection conn = null;
        PreparedStatement p = null;
        int result = -1;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("DELETE FROM tblMembers WHERE memberID = ?");
            p.setInt(1, memberID);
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
