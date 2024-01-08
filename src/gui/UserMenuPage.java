package gui;



import api.Data;
import api.User;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class   UserMenuPage extends JDialog {
    JButton searchButton, favButton, logoutButton;
    Data data;
    User account;

    public UserMenuPage(JFrame parent, Data data, User account) {
        super(parent, "UserMenu", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        buildUI(parent);
        pack();
        setVisible(true);
    }

    final private void buildUI(JFrame parent) {
        setLayout(new BorderLayout());

        JPanel panelButtons = new JPanel();
        searchButton = new JButton("Search");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SearchPage(parent,data, account);
            }
        });
        panelButtons.add(searchButton);

        favButton = new JButton("Favorites");
        favButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new FavoritesPage(parent,data, account);
            }
        });
        panelButtons.add(favButton);

        logoutButton = new JButton("Logout"); // Step 2
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                data.saveToFile();
                dispose(); // Close the current dialog
                parent.dispose(); // Close the main frame
                System.exit(0); // Terminate the program
            }
        });
        panelButtons.add(logoutButton);
        add(panelButtons, BorderLayout.PAGE_END);
    }
}


