package com.restaurant.gui;

import com.restaurant.dao.DBConnection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MyOrdersFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public MyOrdersFrame() {

        setTitle("MY ORDERS");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(18,18,18));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(25,25,25));
        header.setBorder(new EmptyBorder(20,25,20,25));

        JLabel title = new JLabel("MY ORDERS");
        title.setForeground(new Color(255,140,0));
        title.setFont(new Font("SansSerif", Font.BOLD, 30));

        JLabel subtitle =
                new JLabel("Track all your restaurant orders");

        subtitle.setForeground(Color.GRAY);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel textPanel = new JPanel(new GridLayout(2,1));
        textPanel.setBackground(new Color(25,25,25));

        textPanel.add(title);
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.WEST);

        // TABLE MODEL
        model = new DefaultTableModel();

        model.addColumn("ORDER ID");
        model.addColumn("TOTAL PRICE");
        model.addColumn("STATUS");

        // TABLE
        table = new JTable(model);

        table.setBackground(new Color(35,35,35));
        table.setForeground(Color.WHITE);

        table.setGridColor(new Color(60,60,60));

        table.setRowHeight(35);

        table.setFont(new Font("SansSerif", Font.PLAIN, 15));

        table.getTableHeader().setBackground(
                new Color(255,140,0));

        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 15));

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.getViewport().setBackground(
                new Color(30,30,30));

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder());

        // LOAD DATA
        loadOrders();

        // FOOTER
        JPanel footer = new JPanel();
        footer.setBackground(new Color(25,25,25));
        footer.setBorder(new EmptyBorder(12,12,12,12));

        JLabel footerText =
                new JLabel("Restaurant Order History");

        footerText.setForeground(Color.GRAY);
        footerText.setFont(
                new Font("SansSerif", Font.PLAIN, 13));

        footer.add(footerText);

        // ADD
        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    // LOAD ORDERS
    private void loadOrders() {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM orders WHERE user_id = ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, LoginFrame.currentUserId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id"),

                        rs.getDouble("total_price") + " ₸",

                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}