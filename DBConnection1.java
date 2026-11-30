
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection1 {

    public static Connection getConnection()
            throws SQLException {

        String url =
                "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "admin@123";

        return DriverManager.getConnection(
                url, username, password);
    }
}
