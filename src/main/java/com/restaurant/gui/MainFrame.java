package com.restaurant.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("TASTY HOUSE");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // MAIN PANEL
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(15, 15, 15));

        // TOP PANEL
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setBackground(new Color(20, 20, 20));
        topPanel.setBorder(new EmptyBorder(25, 35, 25, 35));

        JLabel logo = new JLabel("TASTY HOUSE");
        logo.setForeground(new Color(255, 140, 0));
        logo.setFont(new Font("SansSerif", Font.BOLD, 34));

        JLabel welcome = new JLabel("Premium Restaurant Experience");
        welcome.setForeground(Color.LIGHT_GRAY);
        welcome.setFont(new Font("SansSerif", Font.PLAIN, 16));

        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new GridLayout(2,1));
        logoPanel.setBackground(new Color(20,20,20));

        logoPanel.add(logo);
        logoPanel.add(welcome);

        topPanel.add(logoPanel, BorderLayout.WEST);

        // 🔥 LOGOUT BUTTON (НОВОЕ)
        JButton logoutBtn = new JButton("Logout");

        logoutBtn.setBackground(new Color(200, 60, 60));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        logoutBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(20,20,20));
        rightPanel.add(logoutBtn);

        topPanel.add(rightPanel, BorderLayout.EAST);

        // CENTER PANEL
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 2, 30, 30));
        centerPanel.setBackground(new Color(15, 15, 15));
        centerPanel.setBorder(new EmptyBorder(40, 50, 40, 50));

        JButton menuButton = createCardButton("OPEN MENU", "Browse restaurant menu");
        JButton orderButton = createCardButton("PLACE ORDER", "Quick food ordering");
        JButton cartButton = createCardButton("CART", "View selected items");
        JButton myOrdersButton = createCardButton("MY ORDERS", "Track your orders");

        menuButton.addActionListener(e -> new MenuFrame());
        orderButton.addActionListener(e -> new OrderFrame());
        cartButton.addActionListener(e -> new CartFrame());
        myOrdersButton.addActionListener(e -> new MyOrdersFrame());

        centerPanel.add(menuButton);
        centerPanel.add(orderButton);
        centerPanel.add(cartButton);
        centerPanel.add(myOrdersButton);

        // FOOTER
        JPanel footer = new JPanel();
        footer.setBackground(new Color(20, 20, 20));
        footer.setBorder(new EmptyBorder(15,15,15,15));

        JLabel footerText = new JLabel(
                "Fast Delivery • Best Taste • Premium Service"
        );

        footerText.setForeground(Color.GRAY);
        footerText.setFont(new Font("SansSerif", Font.PLAIN, 14));

        footer.add(footerText);

        // ADD ALL
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    private JButton createCardButton(String title, String subtitle) {

        JButton button = new JButton();
        button.setLayout(new BorderLayout());

        button.setBackground(new Color(35, 35, 35));
        button.setBorder(BorderFactory.createLineBorder(new Color(55,55,55), 2));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel subLabel = new JLabel(subtitle);
        subLabel.setForeground(Color.GRAY);
        subLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new GridLayout(2,1));
        textPanel.setBackground(new Color(35,35,35));
        textPanel.setBorder(new EmptyBorder(25,25,25,25));

        textPanel.add(titleLabel);
        textPanel.add(subLabel);

        button.add(textPanel, BorderLayout.CENTER);

        return button;
    }
}