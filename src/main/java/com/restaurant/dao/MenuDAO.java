package com.restaurant.dao;

import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MenuDAO {

    public DefaultTableModel getMenuTableModel() {

        DefaultTableModel model =
                new DefaultTableModel(new String[]{"ID", "Name", "Price"}, 0);

        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM menu";

            var rs = conn.prepareStatement(sql).executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return model;
    }
    // добавить блюдо
    public void addMenu(String name, double price) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO menu(name, price) VALUES (?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setDouble(2, price);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void updateMenu(int id, String name, double price) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE menu SET name=?, price=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteMenu(int id) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM menu WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // показать меню
    public void getAllMenu() {
        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM menu";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("📋 MENU:");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
