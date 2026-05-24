package com.restaurant.gui;

import com.restaurant.dao.UserDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public static int currentUserId;

    public LoginFrame() {

        setTitle("FOODIE EXPRESS");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // MAIN PANEL
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(1, 2));

        // ================= LEFT PANEL =================
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(15, 15, 15));
        leftPanel.setLayout(null);

        JLabel logo = new JLabel("FOODIE");
        logo.setBounds(80, 120, 300, 70);
        logo.setForeground(new Color(255, 140, 0));
        logo.setFont(new Font("SansSerif", Font.BOLD, 52));

        JLabel logo2 = new JLabel("EXPRESS");
        logo2.setBounds(80, 180, 350, 70);
        logo2.setForeground(Color.WHITE);
        logo2.setFont(new Font("SansSerif", Font.BOLD, 52));

        JLabel desc = new JLabel(
                "<html>Premium food delivery platform<br>" +
                        "with fast ordering and modern service.</html>"
        );

        desc.setBounds(85, 290, 320, 80);
        desc.setForeground(Color.LIGHT_GRAY);
        desc.setFont(new Font("SansSerif", Font.PLAIN, 18));

        JPanel orangeLine = new JPanel();
        orangeLine.setBounds(80, 390, 220, 4);
        orangeLine.setBackground(new Color(255, 140, 0));

        leftPanel.add(logo);
        leftPanel.add(logo2);
        leftPanel.add(desc);
        leftPanel.add(orangeLine);

        // ================= RIGHT PANEL =================
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(28, 28, 28));
        rightPanel.setLayout(null);

        JLabel loginTitle = new JLabel("Welcome Back");
        loginTitle.setBounds(120, 80, 300, 40);
        loginTitle.setForeground(Color.WHITE);
        loginTitle.setFont(new Font("SansSerif", Font.BOLD, 34));

        JLabel loginSub = new JLabel("Login to continue");
        loginSub.setBounds(125, 120, 250, 30);
        loginSub.setForeground(Color.GRAY);
        loginSub.setFont(new Font("SansSerif", Font.PLAIN, 16));

        // USERNAME
        JLabel usernameLabel = new JLabel("USERNAME");
        usernameLabel.setBounds(80, 200, 120, 25);
        usernameLabel.setForeground(Color.GRAY);
        usernameLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        usernameField = new JTextField();
        usernameField.setBounds(80, 230, 300, 45);
        styleField(usernameField);

        // PASSWORD
        JLabel passwordLabel = new JLabel("PASSWORD");
        passwordLabel.setBounds(80, 300, 120, 25);
        passwordLabel.setForeground(Color.GRAY);
        passwordLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        passwordField = new JPasswordField();
        passwordField.setBounds(80, 330, 300, 45);
        styleField(passwordField);

        // LOGIN BUTTON
        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(80, 420, 300, 50);

        loginButton.setBackground(new Color(255, 140, 0));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(new EmptyBorder(0,0,0,0));
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginButton.addActionListener(e -> login());

        // REGISTER
        JButton registerButton =
                new JButton("Create new account");

        registerButton.setBounds(135, 500, 180, 30);

        registerButton.setForeground(Color.GRAY);
        registerButton.setBackground(null);

        registerButton.setBorderPainted(false);
        registerButton.setFocusPainted(false);

        registerButton.setFont(
                new Font("SansSerif", Font.PLAIN, 14));

        registerButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        registerButton.addActionListener(e ->
                new RegisterFrame());

        // ADD RIGHT
        rightPanel.add(loginTitle);
        rightPanel.add(loginSub);

        rightPanel.add(usernameLabel);
        rightPanel.add(usernameField);

        rightPanel.add(passwordLabel);
        rightPanel.add(passwordField);

        rightPanel.add(loginButton);
        rightPanel.add(registerButton);

        // ADD TO MAIN
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);

        setVisible(true);
    }

    // FIELD STYLE
    private void styleField(JTextField field) {

        field.setBackground(new Color(40, 40, 40));

        field.setForeground(Color.WHITE);

        field.setCaretColor(Color.WHITE);

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(65,65,65), 2),
                new EmptyBorder(5,15,5,15)
        ));

        field.setFont(new Font("SansSerif", Font.PLAIN, 16));
    }

    // LOGIN
    private void login() {

        String username = usernameField.getText();

        String password =
                new String(passwordField.getPassword());

        UserDAO userDAO = new UserDAO();

        // ADMIN
        if (username.equals("admin")
                && password.equals("1234")) {

            JOptionPane.showMessageDialog(this,
                    "Welcome Admin");

            new AdminPanel();

            dispose();

            return;
        }

        // CUSTOMER
        int userId =
                userDAO.loginUser(username, password);

        if (userId != -1) {

            currentUserId = userId;

            JOptionPane.showMessageDialog(this,
                    "Login successful");

            new MainFrame();

            dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid username or password");
        }
    }
}