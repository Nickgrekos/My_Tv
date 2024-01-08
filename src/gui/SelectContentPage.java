package gui;

import api.Admin;
import api.Data;
import api.Movies;
import api.Series;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SelectContentPage extends JDialog {
    Data data;
    Admin account;
    public SelectContentPage(JFrame parent, Data data, Admin account){
        super(parent, "Select content for edit", true);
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

                JButton selectButton = new JButton("select");
                selectButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (data.getMovies().containsKey(titleField.getText())){
                            new AddMoviePage(parent, data, account, titleField.getText());
                        }
                    }
                });
                panel.add(titleLabel);
                panel.add(titleField);
                panel.add(selectButton);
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

                JButton selectButton = new JButton("select");
                selectButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {

                       //new AddSeriesPage(parent, data, account, titleField.getText());
                    }
                });
                panel.add(titleLabel);
                panel.add(titleField);
                panel.add(selectButton);
            }
        }
        add(panel, BorderLayout.PAGE_END);
    }
}
