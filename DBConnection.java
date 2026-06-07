package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java
 * Course : SE-409 — Advanced Enterprise Java
 * Student: Fahim Reza | ID: 1032
 *
 * Provides a JDBC connection to MySQL database.
 */
public class DBConnection {

    private static final String URL      = "jdbc:mysql://localhost:3306/student_result_db";
    private static final String USER     = "root";
    private static final String PASSWORD = "";   // ← apnar MySQL password din

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found! Add mysql-connector-j.jar", e);
        }
    }
}
