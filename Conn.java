package travel.management.system;
import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    
    Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL Driver
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/travelmanagementsystem", "root", "Amanasthana@09"); 
            s = c.createStatement(); // Initialize Statement
        } catch (Exception e) {
            e.printStackTrace(); // Print exception for debugging
        }
    }
}
