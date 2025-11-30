import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:sqlite:student.db";

    public static Connection getConnection() {
        try {
            Class.forName("org.sqlite.JDBC");  // IMPORTANT LINE
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
