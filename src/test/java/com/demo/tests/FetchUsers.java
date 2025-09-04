package com.demo.tests;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FetchUsers {

    // REUSE THIS in your Selenium test later
    public static List<String[]> getUsersFromDB() {
        String url = "jdbc:mysql://localhost:3306/automation_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=Asia/Kolkata";
        String dbUser = "root";               // <-- change to your MySQL username
        String dbPass = "admin123"; // <-- change to your MySQL password

        String query = "SELECT username, password FROM user_accounts ORDER BY id";

        List<String[]> users = new ArrayList<>();

        try {
            // (Optional on modern JDBC) Ensure driver is available:
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(url, dbUser, dbPass);
                 PreparedStatement ps = conn.prepareStatement(query);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String u = rs.getString("username");
                    String p = rs.getString("password");
                    users.add(new String[]{u, p});
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch users from DB", e);
        }
        return users;
    }

    // Quick manual check: run this class directly
    public static void main(String[] args) {
        List<String[]> users = getUsersFromDB();
        System.out.println("Total users fetched: " + users.size());
        for (String[] row : users) {
            System.out.println(row[0] + " : " + row[1]);
        }
    }
}

