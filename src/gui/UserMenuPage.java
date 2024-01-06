package gui;


import src.api.Data;
import src.api.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class   UserMenuPage extends JDialog {
    JButton searchButton, favButton;
    Data data;
    User account;

    public UserMenuPage(JFrame parent, Data data, User account) {
        super(parent, "Menu", true);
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
                new FavoritesPage(parent,data,"Favorites List", account, account.getFavorites());
            }
        });
        panelButtons.add(favButton);

        add(panelButtons, BorderLayout.PAGE_END);
    }
}


