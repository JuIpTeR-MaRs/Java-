import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
private static final String URL = "jdbc:mysql://localhost:3306/testdb";
 private static final String USERNAME = "your_username";
 private static final String PASSWORD = "your_password";

 static {
 try {
// 加载数据库驱动
Class.forName("com.mysql.cj.jdbc.Driver");
} catch (ClassNotFoundException e) {
 throw new RuntimeException("Failed to load MySQL JDBC driver", e);
 }
 }
 public static Connection getConnection() throws SQLException {
 return DriverManager.getConnection(URL, USERNAME, PASSWORD);
 }
}