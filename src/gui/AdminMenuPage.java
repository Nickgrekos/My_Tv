package gui;



import api.Admin;
import api.Data;



import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminMenuPage extends JDialog {
    JButton searchButton, addContentButton, editContentButton, deleteContentButton;
    Data data;
    Admin account;

    public AdminMenuPage(JFrame parent, Data data, Admin account) {
        super(parent, "AdminMenu", true);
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
                new SearchPage(parent, data, account);
            }
        });
        panelButtons.add(searchButton);

        addContentButton = new JButton("Add Content");

        addContentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //new FavoritesPage(parent,data,"Favorites List", account, account.getFavorites());
            }
        });
        panelButtons.add(addContentButton);


        editContentButton = new JButton("Edit content");
        editContentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //
            }
        });
        panelButtons.add(editContentButton);


        deleteContentButton = new JButton("Add a Movie");
        deleteContentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //new FavoritesPage(parent,data,"Favorites List", account, account.getFavorites());
            }
        });
        panelButtons.add(deleteContentButton);

        add(panelButtons, BorderLayout.PAGE_END);
    }
}
