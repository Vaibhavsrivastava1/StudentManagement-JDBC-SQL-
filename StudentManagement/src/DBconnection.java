import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {

    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USER = "root";
    private static final String PASSWORD = "vaibhav";

    public static Connection getConnection() {
        Connection con = null;
        try {
            // Load the driver class (optional in newer versions)
             Class.forName("com.mysql.cj.jdbc.Driver");
          
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("❌ Database connection failed: " + e.getMessage());
        }
        return con;
    }
}
