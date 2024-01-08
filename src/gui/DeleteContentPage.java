package gui;

import api.Admin;
import api.Data;
import api.Movies;
import api.Series;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeleteContentPage extends JDialog {
    Data data;
    Admin account;
    public DeleteContentPage(JFrame parent, Data data, Admin account){
        super(parent, "Delete content", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        buildUI(parent);
        pack();
        setVisible(true);
    }

    final private void buildUI(JFrame parent){
        setLayout(new BorderLayout());
        JPanel panel = new JPanel(new GridLayout(data.getMovies().size()+data.getSeries().size(), 3));
        if (data.getMovies().isEmpty()){
            JTextField noMovies = new JTextField("no movies found");
            noMovies.setEditable(false);
            panel.add(noMovies);
        }
        else{
            for(Movies m: data.getMovies().values()){
                JLabel titleLabel = new JLabel("Title:");
                JTextField titleField = new JTextField(10);
                titleField.setText(m.getTitle());
                titleField.setEditable(false);

                JButton deleteButton = new JButton("delete");
                deleteButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(e.getSource()== deleteButton){
                            data.deleteMovie(m.getTitle());
                            deleteButton.setText("deleted");
                            deleteButton.setEnabled(false);
                        }
                    }
                });
                panel.add(titleLabel);
                panel.add(titleField);
                panel.add(deleteButton);
            }
        }

        if (data.getSeries().isEmpty()){
            JTextField noSeries = new JTextField("no Series found");
            noSeries.setEditable(false);
            panel.add(noSeries);
        }
        else{
            for(Series s: data.getSeries().values()){
                JLabel titleLabel = new JLabel("Title:");
                JTextField titleField = new JTextField(10);
                titleField.setText(s.getTitle());
                titleField.setEditable(false);

                JButton deleteButton = new JButton("delete");
                deleteButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(e.getSource()== deleteButton){
                            data.deleteSeries(s.getTitle());
                            deleteButton.setText("deleted");
                            deleteButton.setEnabled(false);
                        }
                    }
                });
                panel.add(titleLabel);
                panel.add(titleField);
                panel.add(deleteButton);
            }
        }


        add(panel, BorderLayout.PAGE_END);
    }
}
