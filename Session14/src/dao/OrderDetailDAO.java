package dao;

import java.sql.Connection;
import java.util.List;

public class OrderDetailDAO {
    public void insertBatch(Connection conn, int orderId, List<Integer> productIds) throws Exception {
        String sql = "INSERT INTO order_details(order_id, product_id) VALUES(?, ?)";
        try (var pstmt = conn.prepareStatement(sql)) {
            for (int productId : productIds) {
                pstmt.setInt(1, orderId);
                pstmt.setInt(2, productId);
                pstmt.addBatch();
            }
            pstmt.executeBatch();
        }
    }
}
