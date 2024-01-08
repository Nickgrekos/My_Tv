package gui;
import api.Data;
import api.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationPage extends JDialog {

    private JTextField firstNameField, lastNameField, usernameField;
    private JPasswordField passwordField;
    private JButton registerButton;
    private Data data;


    public RegistrationPage(JFrame parent) {
        super(parent, "Registration Page", true);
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
        firstNameField = new JTextField(20);
        lastNameField = new JTextField(20);
        passwordField = new JPasswordField(20);

        JPanel panelData = new JPanel(new GridLayout(4, 2));

        panelData.add(new JLabel("First Name:"));
        panelData.add(firstNameField);

        panelData.add(new JLabel("Last Name:"));
        panelData.add(lastNameField);

        panelData.add(new JLabel("Username:"));
        panelData.add(usernameField);

        panelData.add(new JLabel("Password:"));
        panelData.add(passwordField);

        add(panelData, BorderLayout.CENTER);

        JPanel panelButtons = new JPanel();
        registerButton = new JButton("Create Account");
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                    register(parent);
                }
        });

        panelButtons.add(registerButton);
        add(panelButtons, BorderLayout.PAGE_END);
    }

    private void register(JFrame parent) {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String username = usernameField.getText();
        char[] passwordChars = passwordField.getPassword();
        String password = new String(passwordChars);

        if (username.isEmpty() || password.isEmpty()|| firstName.isEmpty() || lastName.isEmpty())
            JOptionPane.showMessageDialog(this, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
        else if (username.contains("admin"))
            JOptionPane.showMessageDialog(this, "Sign Up is not available for Adminstrators", "Error", JOptionPane.ERROR_MESSAGE);
        else if (User.userExists(data,username))
            JOptionPane.showMessageDialog(this, "Username already exists", "Error", JOptionPane.ERROR_MESSAGE);
        else {
            User newUser = new User(username, password, firstName, lastName);
            data.userAdd(newUser); // adding user
            dispose();
            new UserMenuPage(parent,data, newUser);
        }
    }

}



