package BankManagementSystem;

import java.sql.*;

public class Conn {

    Connection connection;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bankmangementsystem?useSSL=false&serverTimezone=UTC",
                "root",
                "gondas@04"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public PreparedStatement prepare(String sql) throws SQLException {
        return connection.prepareStatement(sql);
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
