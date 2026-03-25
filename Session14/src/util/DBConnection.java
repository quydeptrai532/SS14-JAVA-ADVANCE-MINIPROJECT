package util;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnection {
    private static Connection conn;
    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = java.sql.DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/flashsale",
                        "root",
                        "anlinh.99"
                );
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return conn;
    }
}
