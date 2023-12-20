package gui;

import api.Data;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartPage extends JFrame {

    private JButton loginButton;
    private JButton signUpButton;
    private Data data;

    public StartPage(Data data) {
        this.data = data;
        setTitle("Start Page");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);

        initFields(data);
        addFields();

        setLocationRelativeTo(null); // Center the frame on the screen
        setVisible(true);
    }

    private void initFields(Data data) {
        loginButton = new JButton("Login");
        signUpButton = new JButton("Sign Up");

        // if Login is clicked move to Login Page
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginPage(data);
            }
        });
        // if Sign Up is clicked move to Registration Page
        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RegistrationPage(data);
            }
        });
    }

    private void addFields() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER));

        panel.add(loginButton);
        panel.add(signUpButton);

        add(panel);
    }


}
