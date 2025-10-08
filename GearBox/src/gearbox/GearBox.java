
package gearbox;
import java.sql.Connection;
import java.sql.DriverManager;


public class GearBox {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
    public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            String url = "jdbc:mysql://localhost:3306/gearbox"; // your database name
            String user = "root"; // default XAMPP user
            String pass = "";     // empty if you didn’t set a password
            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Connected to MySQL Database Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }

    public static void main(String[] args) {
        getConnection(); // test connection
    }
}
}
