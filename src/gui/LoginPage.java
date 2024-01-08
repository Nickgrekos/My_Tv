package gui;

import api.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class LoginPage extends JDialog {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private Data data;

    public LoginPage(JFrame parent) {
        super(parent, "Login Page", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        data = new Data();
        data.loadFromFile();
        buildUI(parent);
        pack();
        setVisible(true);
    }


    final private void buildUI(JFrame parent) {
        setLayout(new BorderLayout());

        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);

        JPanel panelData = new JPanel(new GridLayout(2, 2));

        panelData.add(new JLabel("Username:"));
        panelData.add(usernameField);

        panelData.add(new JLabel("Password:"));
        panelData.add(passwordField);

        add(panelData, BorderLayout.CENTER);

        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.CENTER)); // Panel for login button
        loginButton = new JButton("Login");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login(parent);
            }
        });

        panelButtons.add(loginButton);
        add(panelButtons, BorderLayout.PAGE_END);
    }


    public void login(JFrame parent) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        Accounts account = Accounts.authentication(data,username,password);

        if (username.isEmpty() || password.isEmpty())
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
        else {
            if (account == null)
                JOptionPane.showMessageDialog(this, "Account does NOT exist!", "Error", JOptionPane.ERROR_MESSAGE);
            else if (account instanceof User) { //user account
                dispose();
                new UserMenuPage(parent, data, (User) account);
            } else if (account instanceof Admin) { //Admin account
                dispose();
                new AdminMenuPage(parent, data, (Admin) account);
            }
        }
    }


}
