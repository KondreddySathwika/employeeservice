import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection con = null;

    public static Connection getConnection() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE",
                "projectuser",
                "project123"
            );

        } catch (Exception e) {
            System.out.println("Database Error: " + e);
        }
        return con;
    }
}
