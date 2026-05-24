package com.restaurant.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // ADD USER
    public void addUser(String name, String username, String password) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "INSERT INTO users(name, username, password) VALUES (?, ?, ?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, username);
            ps.setString(3, password);

            ps.executeUpdate();

            System.out.println("✅ User added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // REGISTER USER
    public void registerUser(String name,
                             String username,
                             String password) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "INSERT INTO users(name, username, password, role) VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, username);
            ps.setString(3, password);
            ps.setString(4, "CUSTOMER");

            ps.executeUpdate();

            System.out.println("Registration successful!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LOGIN
    public int loginUser(String username, String password) {

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt("id"); // 👈 ID пользователя
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
    // DELETE USER
    public void deleteUser(int id) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM users WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("User deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public ResultSet getAllUsers() {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM users";

            PreparedStatement ps = conn.prepareStatement(sql);

            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}