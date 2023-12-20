package gui;
import api.Data;
import api.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationPage extends JFrame {

    private JTextField firstNameField, lastNameField, usernameField;
    private JPasswordField passwordField;
    private JButton registerButton;
    private Data data;

    public RegistrationPage(Data data) {
        this.data = data;
        setTitle("Sign Up");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initFields();
        addFields();

        setLocationRelativeTo(null); // Center the frame
        setVisible(true);
    }

    private void initFields() {
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        registerButton = new JButton("Create Account");

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                register();
            }
        });
    }

    private void addFields() {
        setLayout(new GridLayout(3, 2));

        add(new JLabel("First Name:"));
        add(firstNameField);

        add(new JLabel("Last Name:"));
        add(lastNameField);

        add(new JLabel("Username:"));
        add(usernameField);

        add(new JLabel("Password:"));
        add(passwordField);

        add(registerButton);
    }

    private void register() {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String username = usernameField.getText();
        char[] passwordChars = passwordField.getPassword();
        String password = new String(passwordChars);

        if (username.isEmpty() || password.isEmpty())
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
        else if (username.contains("admin"))
            JOptionPane.showMessageDialog(this, "Sign Up is not available for Adminstrators", "Error", JOptionPane.ERROR_MESSAGE);
        else if (User.userExists(data,username))
            JOptionPane.showMessageDialog(this, "Username already exists", "Error", JOptionPane.ERROR_MESSAGE);
        else {
            User newUser = new User(username, password, firstName, lastName);
            data.userAdd(newUser); // adding user
            //new ............ moving to the next page
        }
    }

}



