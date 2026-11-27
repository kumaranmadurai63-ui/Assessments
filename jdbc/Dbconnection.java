package jdbc;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {

    String url = "jdbc:mysql://localhost:3306/";
    String username = "root";
    String password = "Kumaran@143";

    public Connection dbconnection() {
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully");
        } catch (SQLException e) {
            System.out.println("Connection error: " + e.getMessage());
        }

        return conn;
    }
}