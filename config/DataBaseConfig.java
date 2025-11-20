package config;

import java.sql.*;

public class DataBaseConfig {
    private static String url = "jdbc:mysql://localhost:3306/bookmyshows";
    private static String userName = "root";
    private static String password = "nitin";

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url, userName, password);
    }
}
