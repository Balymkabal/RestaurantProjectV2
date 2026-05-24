package com.restaurant.gui;

import com.restaurant.dao.DBConnection;
import com.restaurant.dao.OrderDAO;
import com.restaurant.network.Client;
import com.restaurant.threads.OrderProcessingThread;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

public class OrderFrame extends JFrame {

    private JComboBox<String> menuBox;
    private Map<String, Double> prices = new HashMap<>();

    public OrderFrame() {

        setTitle("Place Order");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 30));
        panel.setLayout(null);

        JLabel title = new JLabel("Place Order");
        title.setForeground(Color.ORANGE);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setBounds(120, 30, 300, 40);

        loadMenuFromDB(); // 🔥 ВАЖНО

        menuBox = new JComboBox<>(prices.keySet().toArray(new String[0]));
        menuBox.setBounds(140, 120, 220, 35);

        JButton orderButton = new JButton("ORDER NOW");
        orderButton.setBounds(140, 220, 200, 45);
        orderButton.setBackground(Color.ORANGE);
        orderButton.setForeground(Color.WHITE);

        orderButton.addActionListener(e -> createOrder());

        panel.add(title);
        panel.add(menuBox);
        panel.add(orderButton);

        add(panel);
        setVisible(true);
    }

    // 🔥 ЗАГРУЗКА МЕНЮ ИЗ БАЗЫ
    private void loadMenuFromDB() {

        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM menu");

            while (rs.next()) {
                prices.put(
                        rs.getString("name"),
                        rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createOrder() {

        String item = (String) menuBox.getSelectedItem();
        double price = prices.get(item);

        OrderDAO orderDAO = new OrderDAO();

        int orderId = orderDAO.createOrder(
                LoginFrame.currentUserId,
                price
        );

        Client.sendOrder(item);

        new OrderProcessingThread(orderId).start();

        JOptionPane.showMessageDialog(this,
                "Order created!\nItem: " + item +
                        "\nPrice: " + price);
    }
}