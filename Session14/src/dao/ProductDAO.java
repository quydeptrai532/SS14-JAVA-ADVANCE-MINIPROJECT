package dao;

import java.sql.Connection;

public class zProductDAO {
    public int getStockForUpdate(Connection conn, int productId) throws Exception {
        String sql = "SELECT stock FROM products WHERE id = ? FOR UPDATE";
        try (var pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, productId);
            try (var rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("stock");
                } else {
                    throw new Exception("Product not found");
                }
            }
        }
    }

    public void decreaseStock(Connection conn, int productId, int quantity) throws Exception {
        String sql = "UPDATE products SET stock = stock - ? WHERE id = ?";
        try (var pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, quantity);
            pstmt.setInt(2, productId);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new Exception("Failed to decrease stock");
            }
        }
    }
}
