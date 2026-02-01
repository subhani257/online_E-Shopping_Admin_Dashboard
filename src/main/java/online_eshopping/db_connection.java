package online_eshopping;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class db_connection {
    private static db_connection instance;
    private static String url;
    private static String username;
    private static String password;

    // Load properties only once
    static {
        try (InputStream input = db_connection.class.getClassLoader().getResourceAsStream("online_eshopping/db.properties")
) {
            Properties prop = new Properties();
            if (input == null) {
                throw new IOException("Unable to find db.properties");
            }
            prop.load(input);
            url = prop.getProperty("db.url");
            username = prop.getProperty("db.username");
            password = prop.getProperty("db.password");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private db_connection() {}

    public static db_connection getInstance() {
        if (instance == null) {
            instance = new db_connection();
        }
        return instance;
    }

    public static Connection getConnection() throws SQLException {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, username, password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            System.out.println("Database connection failed!");
            throw new SQLException("Failed to establish database connection", e);
        }
        return con;
    }
}
