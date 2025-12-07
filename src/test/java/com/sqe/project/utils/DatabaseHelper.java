/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseHelper {
    // Ensure XAMPP MySQL is running
    private static final String URL = "jdbc:mysql://localhost:3306/automation_project";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    public static String getCredentialsFromDB(String sqlQuery) {
        String result = "";
        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sqlQuery);
            
            if (rs.next()) {
                // Returns "email:password" string
                result = rs.getString("username") + ":" + rs.getString("password");
            }
            con.close();
        } catch (Exception e) {
            System.err.println("Database Connection Failed. Is XAMPP MySQL running?");
            e.printStackTrace();
        }
        return result;
    }
}

