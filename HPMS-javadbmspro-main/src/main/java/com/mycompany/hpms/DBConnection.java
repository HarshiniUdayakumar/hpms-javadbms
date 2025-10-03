package com.mycompany.hpms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // IMPORTANT: Make sure this path is correct for your computer!
    private static final String DB_URL = "jdbc:sqlite:C:/Users/HARSHINI/Desktop/HPMS_DB/hospital.db";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Load the SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");
            // Create a connection to the database
            conn = DriverManager.getConnection(DB_URL);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Connection Error: " + e.getMessage());
        }
        return conn;
    }
}