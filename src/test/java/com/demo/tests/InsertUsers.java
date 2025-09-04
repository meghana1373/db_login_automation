package com.demo.tests;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertUsers {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/automation_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=Asia/Kolkata";
        String dbUser = "root";  
        String dbPass = "admin123"; 

        String insertSQL = "INSERT INTO user_accounts (username, password) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
             PreparedStatement stmt = conn.prepareStatement(insertSQL)) {

            for (int i = 1; i <= 10; i++) {
                stmt.setString(1, "user" + i);
                stmt.setString(2, "pass" + i);
                stmt.executeUpdate();
            }

            System.out.println("✅ Inserted 10 user accounts into DB.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

