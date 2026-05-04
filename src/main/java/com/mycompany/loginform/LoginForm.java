/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginform;

/**
 *
 * @author 25078185
 */  import javax.swing.*;
import java.awt.*;
import java.awt.event.*;




public class LoginForm extends JFrame {

    // Components
    JTextField usernameField;
    JPasswordField passwordField;
    JRadioButton adminRadio, userRadio;
    JButton submitButton, cancelButton;
    JLabel resultsLabel;

    ButtonGroup group;

    public LoginForm() {
        setTitle("Login Form");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel layout (similar structure to your design)
        JPanel panel = new JPanel();
        panel.setLayout(null);

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 30, 100, 25);
        panel.add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 30, 150, 25);
        panel.add(usernameField);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 70, 100, 25);
        panel.add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 70, 150, 25);
        panel.add(passwordField);

        // Radio Buttons
        adminRadio = new JRadioButton("Admin");
        adminRadio.setBounds(150, 110, 70, 25);

        userRadio = new JRadioButton("User");
        userRadio.setBounds(230, 110, 70, 25);

        group = new ButtonGroup();
        group.add(adminRadio);
        group.add(userRadio);

        panel.add(adminRadio);
        panel.add(userRadio);

        // Buttons
        submitButton = new JButton("Submit");
        submitButton.setBounds(100, 160, 80, 30);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(200, 160, 80, 30);

        panel.add(submitButton);
        panel.add(cancelButton);

        // Result Label
        resultsLabel = new JLabel("");
        resultsLabel.setBounds(100, 210, 250, 25);
        panel.add(resultsLabel);

        add(panel);

        // SUBMIT BUTTON LOGIC
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                String role = "";

                if (adminRadio.isSelected()) {
                    role = "Admin";
                } else if (userRadio.isSelected()) {
                    role = "User";
                }

                if (username.isEmpty() || password.isEmpty() || role.isEmpty()) {
                    resultsLabel.setText("Please fill in all fields!");
                    return;
                }

                if (username.equals("admin") && password.equals("1234") && role.equals("Admin")) {
                    resultsLabel.setText("Admin login successful!");
                } 
                else if (username.equals("user") && password.equals("1234") && role.equals("User")) {
                    resultsLabel.setText("User login successful!");
                } 
                else {
                    resultsLabel.setText("Invalid login details!");
                }
            }
        });

        // CANCEL BUTTON LOGIC
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                usernameField.setText("");
                passwordField.setText("");
                group.clearSelection();
                resultsLabel.setText("");
                usernameField.requestFocus();
            }
        });
    }

    public static void main(String[] args) {
        new LoginForm().setVisible(true);
    }
}
