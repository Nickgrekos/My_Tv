package gui;

import api.*;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ResultPage {
    private JDialog dialog;
    private JButton viewButton;
    private Accounts account;
    private ArrayList<Content> results;
    private Data data;

    public ResultPage(JFrame parent, Data data, Accounts account, ArrayList<Content> results) {
        dialog = new JDialog(parent, "Search Results", true);
        this.data = data;
        this.account = account;
        this.results = results;
        buildUI(parent);
        dialog.setLocation(parent.getX()+100, parent.getY()+100);
        dialog.pack();
        dialog.setVisible(true);
    }


    final private void buildUI(JFrame parent) {
        boolean isUserAccount = (account instanceof User); // check if it's a User account

        // Adding "Add to Favorites" and "Remove from Favorites" buttons only for User accounts
        String[] columnNames = new String[]{"Title", "Content Type"};

        JTable table = new JTable(new AbstractTableModel() {
            public String getColumnName(int col) {
                return columnNames[col];
            }

            public int getRowCount() {
                return results.size();
            }

            public int getColumnCount() {
                return columnNames.length;
            }

            public Class<?> getColumnClass(int columnIndex) {
                if (isUserAccount && columnIndex == 2)
                    return JPanel.class; // Using JPanel for buttons
                return Object.class;
            }

            public boolean isCellEditable(int row, int col) {
                return isUserAccount && col == 2;
            }

            public Object getValueAt(int row, int col) {
                Content content = results.get(row);
                switch (col) {
                    case 0:
                        return content.getTitle();
                    case 1:
                        if (content instanceof Movies)
                            return "Movie";
                        else if (content instanceof Series)
                            return "Series";
                    default:
                        return null;
                }
            }
        });

        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);

        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(table);
        dialog.add(scrollPane, BorderLayout.CENTER);

        JPanel panelButton = new JPanel();

        JButton addFavButton = new JButton("Add to Favorites");
        addFavButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                ((User) account).addFavorite(results.get(row));

            }
        });
        panelButton.add(addFavButton);

        JButton removeFavButton = new JButton("Remove from Favorites");
        removeFavButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                ((User) account).removeFavorite(results.get(row));
            }
        });
        panelButton.add(removeFavButton);

        viewButton = new JButton("View");
        viewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                /*
                if (row != -1) {
                    new ShowcaseMovieToUser(parent,data,account, results.get(row) );
                }

                 */
            }
        });
        panelButton.add(viewButton);
        dialog.add(panelButton, BorderLayout.PAGE_END);
    }
}