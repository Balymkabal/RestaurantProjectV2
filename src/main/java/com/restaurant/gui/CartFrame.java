package com.restaurant.gui;

import com.restaurant.dao.OrderDAO;
import com.restaurant.service.CartService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class CartFrame extends JFrame {

    public CartFrame() {

        setTitle("MY CART");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(18,18,18));

        // ================= HEADER =================
        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(25,25,25));

        header.setBorder(new EmptyBorder(20,25,20,25));

        JLabel title = new JLabel("SHOPPING CART");

        title.setForeground(new Color(255,140,0));

        title.setFont(new Font("SansSerif", Font.BOLD, 30));

        JLabel subtitle =
                new JLabel("Review your selected food");

        subtitle.setForeground(Color.GRAY);

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 14));

        JPanel textPanel = new JPanel(new GridLayout(2,1));

        textPanel.setBackground(new Color(25,25,25));

        textPanel.add(title);
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.WEST);

        // ================= CART AREA =================
        JTextArea area = new JTextArea();

        area.setEditable(false);

        area.setBackground(new Color(35,35,35));

        area.setForeground(Color.WHITE);

        area.setFont(new Font("Monospaced", Font.PLAIN, 17));

        area.setBorder(new EmptyBorder(20,20,20,20));

        StringBuilder text = new StringBuilder();

        text.append("YOUR ITEMS\n");
        text.append("──────────────────────────\n\n");

        for (var item : CartService.cart) {

            text.append(item.name)
                    .append("\n");

            text.append("Quantity: ")
                    .append(item.quantity)
                    .append("\n");

            text.append("Price: ")
                    .append(item.getTotal())
                    .append(" ₸")
                    .append("\n");

            text.append("\n");
        }

        text.append("──────────────────────────\n");

        text.append("TOTAL: ")
                .append(CartService.getTotal())
                .append(" ₸");

        area.setText(text.toString());

        JScrollPane scrollPane =
                new JScrollPane(area);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder());

        // ================= BOTTOM =================
        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.setBackground(new Color(25,25,25));

        bottomPanel.setBorder(new EmptyBorder(20,20,20,20));

        JLabel totalLabel = new JLabel(
                "TOTAL: " + CartService.getTotal() + " ₸"
        );

        totalLabel.setForeground(Color.WHITE);

        totalLabel.setFont(
                new Font("SansSerif", Font.BOLD, 22));

        JButton orderBtn = new JButton("PLACE ORDER");

        orderBtn.setBackground(new Color(255,140,0));

        orderBtn.setForeground(Color.WHITE);

        orderBtn.setFocusPainted(false);

        orderBtn.setFont(
                new Font("SansSerif", Font.BOLD, 18));

        orderBtn.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        orderBtn.setPreferredSize(
                new Dimension(220,50));

        // ORDER ACTION
        orderBtn.addActionListener(e -> {

            if (CartService.cart.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Cart is empty!");

                return;
            }

            OrderDAO orderDAO = new OrderDAO();

            orderDAO.createOrder(
                    LoginFrame.currentUserId,
                    CartService.getTotal()
            );

            CartService.clear();

            JOptionPane.showMessageDialog(this,
                    "Order created successfully!");

            dispose();
        });

        bottomPanel.add(totalLabel, BorderLayout.WEST);

        bottomPanel.add(orderBtn, BorderLayout.EAST);

        // ADD
        mainPanel.add(header, BorderLayout.NORTH);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }
}