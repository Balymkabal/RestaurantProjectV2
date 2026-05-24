package com.restaurant.gui;

import com.restaurant.dao.DBConnection;
import com.restaurant.model.CartItem;
import com.restaurant.service.CartService;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class MenuFrame extends JFrame {

    public MenuFrame() {

        setTitle("Restaurant Menu");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 10, 10));
        panel.setBackground(new Color(30, 30, 30));

        loadMenu(panel);

        JScrollPane scrollPane = new JScrollPane(panel);
        add(scrollPane);

        setVisible(true);
    }

    private void loadMenu(JPanel panel) {

        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM menu");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");

                JPanel itemPanel = new JPanel(new BorderLayout());
                itemPanel.setBackground(new Color(45, 45, 45));

                JLabel label = new JLabel(name + " - " + price + " tg");
                label.setForeground(Color.WHITE);
                label.setFont(new Font("Arial", Font.BOLD, 16));

                JButton addButton = new JButton("Add to Cart");

                addButton.setBackground(Color.ORANGE);
                addButton.setForeground(Color.WHITE);

                addButton.addActionListener(e -> {

                    CartService.addItem(
                            new CartItem(name, price, 1)
                    );

                    JOptionPane.showMessageDialog(this,
                            name + " added to cart!");
                });

                itemPanel.add(label, BorderLayout.CENTER);
                itemPanel.add(addButton, BorderLayout.EAST);

                panel.add(itemPanel);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}