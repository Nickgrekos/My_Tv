package gui;

import api.*;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class FavoritesPage extends  JDialog {
    private JDialog dialog;
    private Data data;
    private User account;
    ArrayList<Content> favorites;

    public FavoritesPage(JFrame parent, Data data, User account) {
        super(parent, "Favorites Page", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        this.favorites = account.getFavorites();
        this.dialog = this;
        buildUI(parent, account, favorites);
        pack();
        setVisible(true);
    }

    final private void buildUI(JFrame parent, Accounts account, ArrayList<Content> favorites) {
        JTable table = new JTable(new AbstractTableModel() {

            String columnNames[] = {"Title", "Content Type"};

            public String getColumnName(int col) {
                return columnNames[col];
            }
            public int getRowCount() { return favorites.size(); }
            public int getColumnCount() { return columnNames.length; }
            public Object getValueAt(int row, int col) {
                Content result = favorites.get(row);
                switch (col) {
                    case 0: return result.getTitle();
                    case 1: if (result instanceof Movies)
                        return "Movie";
                    else if (result instanceof Series)
                        return "Series";
                    default: return null;
                }
            }

        });
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(table);
        dialog.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel();

        JButton viewButton = new JButton("View");
        viewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row != -1)
                    new ShowcasePage(parent,data,account, favorites.get(row)); // Moving to the display page
            }
        });
        panel.add(viewButton);
        dialog.add(panel, BorderLayout.PAGE_END);
    }
}


