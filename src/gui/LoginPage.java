package gui;

import api.Accounts;
import api.Data;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private Data data;

    public LoginPage(Data data) {
        this.data = data;
        setTitle("Login Page");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initFields(data);
        addFields();
    }

    private void initFields(Data data) {
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        loginButton = new JButton("Login");

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {login(data);}
        });
    }

    private void addFields() {
        setLayout(new GridLayout(3, 2));
        add(new JLabel("Username:"));
        add(usernameField);
        add(new JLabel("Password:"));
        add(passwordField);
        add(loginButton);
    }

    public void login(Data data) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        Accounts account = Accounts.authentication(data,username,password);

        if(account == null)
            JOptionPane.showMessageDialog(this, "Account does NOT exist!", "Error", JOptionPane.ERROR_MESSAGE);
        else
            //new ............ moving to the next page
    }


}
