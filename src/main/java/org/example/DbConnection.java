package org.example;
import java.sql.*;


public class DbConnection {
    public static final String url = "jdbc:mysql://localhost:3306/college";
    public static final String username = "your username";
    public static final String password = "your password";
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url,username,password);
    }
}
