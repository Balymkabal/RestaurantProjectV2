package com.restaurant.gui;

import com.restaurant.dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public RegisterFrame() {

        setTitle("Create Account");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(20, 20, 20));

        JLabel title = new JLabel("Create Account");
        title.setBounds(160, 30, 200, 30);
        title.setForeground(Color.ORANGE);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(70, 100, 100, 30);
        nameLabel.setForeground(Color.WHITE);

        nameField = new JTextField();
        nameField.setBounds(180, 100, 200, 30);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(70, 150, 100, 30);
        usernameLabel.setForeground(Color.WHITE);

        usernameField = new JTextField();
        usernameField.setBounds(180, 150, 200, 30);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(70, 200, 100, 30);
        passwordLabel.setForeground(Color.WHITE);

        passwordField = new JPasswordField();
        passwordField.setBounds(180, 200, 200, 30);

        JButton registerButton = new JButton("REGISTER");
        registerButton.setBounds(180, 260, 200, 40);
        registerButton.setBackground(Color.ORANGE);
        registerButton.setForeground(Color.WHITE);

        registerButton.addActionListener(e -> register());

        // 🔥 BACK BUTTON
        JButton backButton = new JButton("BACK");
        backButton.setBounds(180, 310, 200, 30);
        backButton.setBackground(Color.DARK_GRAY);
        backButton.setForeground(Color.WHITE);

        backButton.addActionListener(e -> {
            new LoginFrame(); // вернуться назад
            dispose();        // закрыть регистрацию
        });

        panel.add(title);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(registerButton);
        panel.add(backButton);

        add(panel);

        setVisible(true);
    }

    private void register() {

        String name = nameField.getText();
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        UserDAO userDAO = new UserDAO();
        userDAO.registerUser(name, username, password);

        JOptionPane.showMessageDialog(this, "Account created!");

        new LoginFrame();
        dispose();
    }
}