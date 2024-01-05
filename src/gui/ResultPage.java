package gui;

import api.Accounts;
import api.Content;
import api.Data;
import api.User;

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

        // Adding a "Favorite" column with checkboxes only for User accounts
        String[] columnNames = isUserAccount
                ? new String[]{"Title", "Content Type", "Favorite"}
                : new String[]{"Title", "Content Type"};

        JTable table = new JTable(new AbstractTableModel() {
            public String getColumnName(int col) {return columnNames[col];}
            public int getRowCount() {return results.size();}
            public int getColumnCount() {return columnNames.length;}

            public Class<?> getColumnClass(int columnIndex) {
                if (isUserAccount && columnIndex == 2)
                    return Boolean.class;
                return Object.class;
            }

            public boolean isCellEditable(int row, int col) {return isUserAccount && col == 2;}

            public Object getValueAt(int row, int col) {
                Content content = results.get(row);
                switch (col) {
                    case 0:
                        return content.getTitle();
                    case 1:
                        return content.getClass().getName();
                    case 2:
                        return isUserAccount ? ((User) account).isFavorite(content) : null;
                    default:
                        return null;
                }
            }

            public void setValueAt(Object value, int row, int col) {
                if (isUserAccount && col == 2) {
                    Content content = results.get(row);
                    boolean isChecked = (Boolean) value;
                    if (isChecked) {
                        ((User) account).addFavorite(content);
                    } else {
                        ((User) account).removeFavorite(content);
                    }
                }
            }
        });

        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(table);
        dialog.add(scrollPane, BorderLayout.CENTER);

        JPanel panelButton = new JPanel();

        viewButton = new JButton("View");
        viewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int viewRow = table.getSelectedRow();
                if (viewRow != -1) {
                    // Move to DisplayPage
                }
            }
        });
        panelButton.add(viewButton);
        dialog.add(panelButton, BorderLayout.PAGE_END);
    }
}
