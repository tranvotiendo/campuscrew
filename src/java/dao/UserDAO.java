package dao;

import dto.UserDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utils.DButil;

/**
 *
 * @author tranvotiendo
 */
public class UserDAO {

    public UserDTO checkLogin(String uid, String pwd) {
        Connection conn = null;
        PreparedStatement p = null;
        ResultSet rs = null;
        UserDTO user = null;

        try {
            conn = DButil.getConnection();
            p = conn.prepareStatement("SELECT userID, fullName, roleID, password, avatarText, clubID "
                    + "FROM tblUsers WHERE userID = ? AND password = ?");
            p.setString(1, uid);
            p.setString(2, pwd);
            rs = p.executeQuery();

            if (rs.next()) {
                int rawClub = rs.getInt("clubID");
                Integer clubID = rs.wasNull() ? null : rawClub;
                user = new UserDTO(
                        rs.getString("userID"),
                        rs.getString("fullName"),
                        rs.getString("roleID"),
                        rs.getString("password"),
                        rs.getString("avatarText"),
                        clubID
                );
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
        return user;
    }
}
