import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnection {

    private static final String URL = "jdbc:mysql://localhost:3308/testdb"; // your database
    private static final String USER = "root"; // your MySQL username
    private static final String PASSWORD = "2003amani"; // your MySQL password

    // Method to get a connection
    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        // Load MySQL JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
