package com.elibrary.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * A utility class to handle database connections.
 */
public class DBConnection {
    // Database connection details
    private static final String DB_URL = "jdbc:derby://localhost:1527/EAD_LibraryDB";
    private static final String DB_USER = "app";
    private static final String DB_PASSWORD = "app";
    private static final String DB_DRIVER = "org.apache.derby.jdbc.ClientDriver";

    /**
     * Establishes and returns a connection to the database.
     * @return a Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        // Load the JDBC driver
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found: " + e.getMessage());
            // In a real app, you'd throw a more specific exception
        }
        
        // Return the connection to the database
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}