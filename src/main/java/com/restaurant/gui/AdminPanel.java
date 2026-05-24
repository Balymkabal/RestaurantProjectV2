package com.restaurant.gui;

import com.restaurant.dao.DBConnection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class AdminPanel extends JFrame {

    private JTable usersTable;
    private JTable menuTable;
    private JTable ordersTable;

    public AdminPanel() {

        setTitle("ADMIN DASHBOARD");
        setSize(1200, 720);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // MAIN
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(18,18,18));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(25,25,25));
        header.setBorder(new EmptyBorder(20,30,20,30));

        JLabel title = new JLabel("ADMIN DASHBOARD");
        title.setForeground(new Color(255,140,0));
        title.setFont(new Font("SansSerif", Font.BOLD, 32));

        JLabel sub =
                new JLabel("Restaurant Management System");

        sub.setForeground(Color.GRAY);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel textPanel = new JPanel(new GridLayout(2,1));
        textPanel.setBackground(new Color(25,25,25));

        textPanel.add(title);
        textPanel.add(sub);

        header.add(textPanel, BorderLayout.WEST);

        JButton logoutBtn = createButton("Logout");

        logoutBtn.setBackground(new Color(200, 50, 50)); // красная аккуратная кнопка

        logoutBtn.addActionListener(e -> {
            new LoginFrame();   // возвращаемся в логин
            dispose();          // закрываем админку
        });

        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(25,25,25));
        rightPanel.add(logoutBtn);

        header.add(rightPanel, BorderLayout.EAST);

        // TABS
        JTabbedPane tabs = new JTabbedPane();

        tabs.setBackground(new Color(35,35,35));
        tabs.setForeground(Color.WHITE);

        // ================= USERS =================
        usersTable = createTable();

        JPanel usersPanel = createDarkPanel();

        JButton loadUsersBtn =
                createButton("Load Users");

        JButton deleteUserBtn =
                createButton("Delete User");

        JPanel usersTop = createTopPanel();

        usersTop.add(loadUsersBtn);
        usersTop.add(deleteUserBtn);

        usersPanel.add(usersTop, BorderLayout.NORTH);

        usersPanel.add(
                new JScrollPane(usersTable),
                BorderLayout.CENTER
        );

        loadUsersBtn.addActionListener(e ->
                loadUsers());

        deleteUserBtn.addActionListener(e -> {

            int row = usersTable.getSelectedRow();

            if (row == -1) return;

            int id = Integer.parseInt(
                    usersTable.getValueAt(row,0).toString());

            try {

                Connection conn =
                        DBConnection.getConnection();

                Statement st =
                        conn.createStatement();

                st.executeUpdate(
                        "DELETE FROM users WHERE id=" + id);

                loadUsers();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        tabs.add("Users", usersPanel);

        // ================= MENU =================
        menuTable = createTable();

        JPanel menuPanel = createDarkPanel();

        JButton loadMenuBtn =
                createButton("Load Menu");

        JButton addMenuBtn =
                createButton("Add Item");

        JButton updateMenuBtn =
                createButton("Update Item");

        JButton deleteMenuBtn =
                createButton("Delete Item");

        JPanel menuTop = createTopPanel();

        menuTop.add(loadMenuBtn);
        menuTop.add(addMenuBtn);
        menuTop.add(updateMenuBtn);
        menuTop.add(deleteMenuBtn);

        menuPanel.add(menuTop, BorderLayout.NORTH);

        menuPanel.add(
                new JScrollPane(menuTable),
                BorderLayout.CENTER
        );

        loadMenuBtn.addActionListener(e ->
                loadMenu());

        addMenuBtn.addActionListener(e -> {

            String name =
                    JOptionPane.showInputDialog("Item Name:");

            String priceStr =
                    JOptionPane.showInputDialog("Price:");

            double price =
                    Double.parseDouble(priceStr);

            try {

                Connection conn =
                        DBConnection.getConnection();

                Statement st =
                        conn.createStatement();

                st.executeUpdate(
                        "INSERT INTO menu(name, price) VALUES('" +
                                name + "', " + price + ")"
                );

                loadMenu();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        updateMenuBtn.addActionListener(e -> {

            int row = menuTable.getSelectedRow();

            if (row == -1) return;

            int id = Integer.parseInt(
                    menuTable.getValueAt(row,0).toString());

            String name =
                    JOptionPane.showInputDialog("New Name:");

            double price =
                    Double.parseDouble(
                            JOptionPane.showInputDialog("New Price:")
                    );

            try {

                Connection conn =
                        DBConnection.getConnection();

                Statement st =
                        conn.createStatement();

                st.executeUpdate(
                        "UPDATE menu SET name='" +
                                name +
                                "', price=" +
                                price +
                                " WHERE id=" + id
                );

                loadMenu();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        deleteMenuBtn.addActionListener(e -> {

            int row = menuTable.getSelectedRow();

            if (row == -1) return;

            int id = Integer.parseInt(
                    menuTable.getValueAt(row,0).toString());

            try {

                Connection conn =
                        DBConnection.getConnection();

                Statement st =
                        conn.createStatement();

                st.executeUpdate(
                        "DELETE FROM menu WHERE id=" + id);

                loadMenu();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        tabs.add("Menu", menuPanel);

        // ================= ORDERS =================
        ordersTable = createTable();

        JPanel ordersPanel = createDarkPanel();

        JButton loadOrdersBtn =
                createButton("Load Orders");

        JPanel ordersTop = createTopPanel();

        ordersTop.add(loadOrdersBtn);

        ordersPanel.add(ordersTop, BorderLayout.NORTH);

        ordersPanel.add(
                new JScrollPane(ordersTable),
                BorderLayout.CENTER
        );

        loadOrdersBtn.addActionListener(e ->
                loadOrders());

        tabs.add("Orders", ordersPanel);

        // ADD
        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(tabs, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    // ================= TABLE STYLE =================
    private JTable createTable() {

        JTable table = new JTable();

        table.setBackground(new Color(35,35,35));
        table.setForeground(Color.WHITE);

        table.setGridColor(new Color(60,60,60));

        table.setRowHeight(30);

        table.setFont(new Font("SansSerif", Font.PLAIN, 14));

        table.getTableHeader().setBackground(
                new Color(255,140,0));

        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 14));

        return table;
    }

    // ================= BUTTON STYLE =================
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(new Color(255,140,0));

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setFont(
                new Font("SansSerif", Font.BOLD, 14));

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ================= PANEL STYLE =================
    private JPanel createDarkPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(new Color(22,22,22));

        return panel;
    }

    private JPanel createTopPanel() {

        JPanel panel = new JPanel();

        panel.setBackground(new Color(28,28,28));

        panel.setBorder(new EmptyBorder(10,10,10,10));

        return panel;
    }

    // ================= LOAD USERS =================
    private void loadUsers() {

        try {

            Connection conn =
                    DBConnection.getConnection();

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM users");

            DefaultTableModel model =
                    new DefaultTableModel();

            model.addColumn("ID");
            model.addColumn("Name");
            model.addColumn("Username");
            model.addColumn("Role");

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("username"),
                        rs.getString("role")
                });
            }

            usersTable.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= LOAD MENU =================
    private void loadMenu() {

        try {

            Connection conn =
                    DBConnection.getConnection();

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM menu");

            DefaultTableModel model =
                    new DefaultTableModel();

            model.addColumn("ID");
            model.addColumn("Name");
            model.addColumn("Price");

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price")
                });
            }

            menuTable.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= LOAD ORDERS =================
    private void loadOrders() {

        try {

            Connection conn =
                    DBConnection.getConnection();

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM orders");

            DefaultTableModel model =
                    new DefaultTableModel();

            model.addColumn("ID");
            model.addColumn("User ID");
            model.addColumn("Total");
            model.addColumn("Status");

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getDouble("total_price"),
                        rs.getString("status")
                });
            }

            ordersTable.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}