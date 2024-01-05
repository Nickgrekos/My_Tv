package gui;

import api.Data;

import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartPage extends JFrame {

    private JButton loginButton;
    private JButton signUpButton;
    private JFrame frame;
    private Data data;

    public StartPage() {
        frame = new JFrame("Project");
        frame.setSize(300, 200);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        buildUI();
        data = new Data();
        data.loadFromFile();
        frame.setVisible(true);
    }

    final private void buildUI() {
        loginButton = new JButton("Login");
        signUpButton = new JButton("Sign Up");

        // if Login is clicked move to Login Page
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginPage(frame);
            }
        });

        // if Sign Up is clicked move to Registration Page
        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RegistrationPage(frame);
            }
        });

        frame.setLayout(new FlowLayout(FlowLayout.CENTER));
        frame.add(loginButton);
        frame.add(signUpButton);
    }
}
