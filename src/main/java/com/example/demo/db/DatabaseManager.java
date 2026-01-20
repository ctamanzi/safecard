package com.example.demo.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {

    // --- IMPORTANT --- 
    // For production, use a proper configuration file or environment variables.
    // Do NOT hardcode credentials in the source code.
    private static final String DB_URL = "jdbc:mysql://localhost:3306/safecard";
    private static final String DB_USER = "root"; // Default XAMPP user
    private static final String DB_PASSWORD = "";     // Default XAMPP password is empty

    private static Connection connection = null;

    /**
     * Establishes a connection to the database.
     *
     * @return A Connection object.
     * @throws SQLException If a database access error occurs.
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                // Register the MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");
                // Open a connection
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                System.out.println("Database connection successful!");
            } catch (ClassNotFoundException e) {
                System.err.println("MySQL JDBC Driver not found.");
                e.printStackTrace();
                throw new SQLException("JDBC Driver not found");
            }
        }
        return connection;
    }

    /**
     * Closes the database connection if it is open.
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                System.err.println("Error closing the database connection.");
                e.printStackTrace();
            }
        }
    }

    // Optional: A simple main method to test the connection
    public static void main(String[] args) {
        try {
            Connection conn = getConnection();
            if (conn != null) {
                System.out.println("Successfully connected to the SafeCard database.");
                closeConnection();
            }
        } catch (SQLException e) {
            System.err.println("Failed to connect to the SafeCard database.");
            e.printStackTrace();
        }
    }
}
