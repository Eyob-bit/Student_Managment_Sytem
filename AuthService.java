package attendance.services;

import java.sql.*;

public class AuthService {
    
    public boolean authenticate(String username, String password, String userType) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND user_type = ?";
        
        try (Connection conn = DatabaseService.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, userType);
            
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}