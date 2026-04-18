import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateDB {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/dating_app", "user", "password");
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("CREATE DATABASE scholarsoft;");
            System.out.println("Database created successfully!");
            conn.close();
        } catch (Exception e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }
}
