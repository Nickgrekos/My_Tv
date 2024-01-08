package gui;

import api.Admin;
import api.Data;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddContentPage extends JDialog {
    JButton goButton;
    JRadioButton selectMovie, selectSeries;
    Data data;
    Admin account;
    boolean isMovie;
    JPanel mainpanel;

    public AddContentPage(JFrame parent, Data data, Admin account){
        super(parent, "Add content", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        buildUI(parent);
        pack();
        setVisible(true);
    }

    final private void buildUI(JFrame parent) {
        setLayout(new BorderLayout());
        mainpanel = new JPanel(new GridLayout(5, 3));


        JLabel numOfSeasonsLabel = new JLabel("Number of seasons:");
        JSpinner numOfSeasonsSpinnner = new JSpinner(new SpinnerNumberModel(0, 0, 20,1));
        mainpanel.add(numOfSeasonsLabel);
        mainpanel.add(numOfSeasonsSpinnner);

        JLabel numOfEpisodesLabel = new JLabel("Number of episodes:");
        JSpinner numOfEpisodesSpinnner = new JSpinner(new SpinnerNumberModel(0, 0, 20,1));
        mainpanel.add(numOfEpisodesLabel);
        mainpanel.add(numOfEpisodesSpinnner);


        JLabel selectionLabel = new JLabel("Select the type of content");
        selectMovie = new JRadioButton("Movie");
        selectSeries = new JRadioButton("Series");
        ButtonGroup group = new ButtonGroup();
        group.add(selectMovie);
        group.add(selectSeries);
        mainpanel.add(selectionLabel);
        mainpanel.add(selectMovie);
        mainpanel.add(selectSeries);

        //default is movie
        selectMovie.setSelected(true);
        numOfSeasonsSpinnner.setEnabled(false);
        numOfEpisodesSpinnner.setEnabled(false);
        isMovie = true;

        selectSeries.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numOfSeasonsSpinnner.setEnabled(true);
                numOfEpisodesSpinnner.setEnabled(true);
                isMovie = false;
            }
        });

        selectMovie.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                numOfSeasonsSpinnner.setEnabled(false);
                numOfEpisodesSpinnner.setEnabled(false);
                isMovie = true;
            }
        });

        goButton = new JButton("Go");
        goButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()== goButton){
                    if (isMovie) {
                        new AddMoviePage(parent, data, account);
                    }
                    else {
                       new AddSeriesPage(parent, data, account,(int)numOfSeasonsSpinnner.getValue(), (int)numOfEpisodesSpinnner.getValue());
                    }

                }
            }
        });
        mainpanel.add(goButton);

        add(mainpanel,BorderLayout.PAGE_END);
    }
}
