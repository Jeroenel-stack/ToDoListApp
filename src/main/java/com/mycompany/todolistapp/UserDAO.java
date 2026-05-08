package com.mycompany.todolistapp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public boolean loginUser(String email, String password) {
    String sql = """
                 SELECT id, first_name, last_name, username, email, age, photo_path
                 FROM users
                 WHERE email = ? AND password_hash = ?
                 """;

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        String hashedPassword = PasswordUtil.hashPassword(password);

        stmt.setString(1, email);
        stmt.setString(2, hashedPassword);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            UserSession.userId = rs.getInt("id");
            UserSession.firstName = rs.getString("first_name");
            UserSession.lastName = rs.getString("last_name");
            UserSession.username = rs.getString("username");
            UserSession.email = rs.getString("email");
            UserSession.age = rs.getInt("age");
            UserSession.photoPath = rs.getString("photo_path");

            System.out.println("Logged in user ID: " + UserSession.userId);

            return true;
        }

    } catch (Exception e) {
        System.out.println("Login error: " + e.getMessage());
        e.printStackTrace();
    }

    return false;
}

    public boolean registerUser(String firstName, String lastName, String email, String password) {
        String sql = "INSERT INTO users (first_name, last_name, email, password_hash) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String hashedPassword = PasswordUtil.hashPassword(password);

            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setString(3, email);
            stmt.setString(4, hashedPassword);

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Register error: " + e.getMessage());
            return false;
        }
    }
    
    public boolean updateProfile(int userId, String firstName, String lastName,
                             String username, String email, int age,
                             String photoPath, String newPassword) {

    if (userId <= 0) {
        System.out.println("Update profile error: Invalid user ID = " + userId);
        return false;
    }

    boolean changePassword = newPassword != null && !newPassword.trim().isEmpty();

    String sql;

    if (changePassword) {
        sql = """
              UPDATE users
              SET first_name = ?, last_name = ?, username = ?, email = ?,
                  age = ?, photo_path = ?, password_hash = ?
              WHERE id = ?
              """;
    } else {
        sql = """
              UPDATE users
              SET first_name = ?, last_name = ?, username = ?, email = ?,
                  age = ?, photo_path = ?
              WHERE id = ?
              """;
    }

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, firstName);
        stmt.setString(2, lastName);
        stmt.setString(3, username);
        stmt.setString(4, email);
        stmt.setInt(5, age);
        stmt.setString(6, photoPath);

        if (changePassword) {
            stmt.setString(7, PasswordUtil.hashPassword(newPassword));
            stmt.setInt(8, userId);
        } else {
            stmt.setInt(7, userId);
        }

        int rowsUpdated = stmt.executeUpdate();

        System.out.println("Rows updated: " + rowsUpdated);

        if (rowsUpdated > 0) {
            UserSession.firstName = firstName;
            UserSession.lastName = lastName;
            UserSession.username = username;
            UserSession.email = email;
            UserSession.age = age;
            UserSession.photoPath = photoPath;

            return true;
        }

    } catch (Exception e) {
        System.out.println("Update profile error: " + e.getMessage());
        e.printStackTrace();
    }

    return false;
}

    public boolean emailExists(String email) {
        String sql = "SELECT id FROM users WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();
            return rs.next();

        } catch (Exception e) {
            System.out.println("Email check error: " + e.getMessage());
            return false;
        }
    }
}