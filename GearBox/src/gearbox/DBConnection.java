package gearbox;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {
        Connection conn = null;
        String url = "jdbc:mysql://localhost:3307/gearbox"; // your XAMPP port
        String user = "root";
        String pass = "";

        try {
            // Explicitly load driver
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            // Now connect
            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Connected to MySQL Database Successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Connection Failed!");
            e.printStackTrace();
        }

        return conn;
    }
}
