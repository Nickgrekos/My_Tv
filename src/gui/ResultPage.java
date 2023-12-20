package gui;

import api.Content;
import api.Data;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ResultPage {
    private JDialog dialog;
    private Data data;

    public ResultPage(JFrame parent,Data data, ArrayList<Content> results) {
        dialog = new JDialog(parent, "Results", true);
        this.data = data;
        dialog.setLocation(parent.getX() + 100, parent.getY() + 100);
        builtUI(results);
        dialog.pack();
        dialog.setVisible(true);
    }



        final private void builtUI(ArrayList<Content> results) {}

    /*
    JButton selectButton = new JButton("Select");
        selectButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Getting the selected movie/series from the list
                String selectedResult = resultList.getSelectedValue();

                // Moving to the display page
                //new DisplayPage(data,selectedResult)

            }
        });

    */

}
