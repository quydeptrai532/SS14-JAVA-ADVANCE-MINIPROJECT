package business;

import dao.*;
import util.DBConnection;

import java.sql.Connection;
import java.util.Arrays;

public class OrderBusiness {
    public void placeOrder(int userId, int productId) {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);
            conn.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);
            ProductDAO productDAO = new ProductDAO();
            OrderDAO orderDAO = new OrderDAO();
            OrderDetailDAO orderDetailDAO = new OrderDetailDAO();

            int stock = productDAO.getStockForUpdate(conn, productId);

            if (stock <= 0) {
                throw new Exception("Out of stock");
            }
            productDAO.decreaseStock(conn, productId, 1);
            int orderId = orderDAO.createOrder(conn, userId);
            orderDetailDAO.insertBatch(conn, orderId, Arrays.asList(productId));

            conn.commit();
            System.out.println("SUCCESS - User " + userId);
        } catch (Exception e) {
            try {
                if (conn != null)
                    conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            System.out.println("FAILED - User " + userId + ": " + e.getMessage());
        } finally {
            try {
                if (conn != null)
                    conn.setAutoCommit(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
