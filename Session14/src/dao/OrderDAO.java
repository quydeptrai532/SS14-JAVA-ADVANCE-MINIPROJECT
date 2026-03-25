package dao;

import java.sql.Connection;

public class OrderDAO {
    public int createOrder(Connection conn, int userId) throws Exception {
        String sql = "INSERT INTO orders (user_id) VALUES (?)";
        try (var pstmt = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, userId);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new Exception("Creating order failed");
            }
            try (var generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                } else {
                    throw new Exception("Creating order failed, no ID obtained");
                }
            }
        }
    }
}
