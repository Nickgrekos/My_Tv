package gui;

import api.Admin;
import api.Data;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddContentPage extends JDialog {
    JButton savebutton;
    JRadioButton selectMovie, selectSeries;
    Data data;
    Admin account;
    public AddContentPage(JFrame parent, Data data, Admin account){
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
        JPanel mainpanel = new JPanel();

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField();
        titleField.setEditable(true);
        mainpanel.add(titleLabel);
        mainpanel.add(titleField);

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField();
        descriptionField.setEditable(true);
        mainpanel.add(descriptionLabel);
        mainpanel.add(descriptionField);

        JLabel kidsSuitabilityLabel = new JLabel("kids Suitability:");
        JTextField kidsSuitabilityField = new JTextField();
        kidsSuitabilityField.setEditable(true);
        mainpanel.add(kidsSuitabilityLabel);
        mainpanel.add(kidsSuitabilityField);

        JLabel starsLabel = new JLabel("Staring:");
        JTextField starsField = new JTextField();
        starsField.setEditable(true);
        mainpanel.add(starsLabel);
        mainpanel.add(starsField);


        JLabel yearOfDisplayLabel = new JLabel("Year of display:");
        JTextField yearOfDisplayField = new JTextField();
        mainpanel.add(yearOfDisplayLabel);
        mainpanel.add(yearOfDisplayField);

        JLabel durationLabel = new JLabel("Duration:");
        JTextField durationfield = new JTextField();
        mainpanel.add(durationLabel);
        mainpanel.add(durationfield);



        JPanel panelSelectionButtons = new JPanel();
        JLabel selectionLabel = new JLabel("Select the type of content");
        selectMovie = new JRadioButton("Movie");
        selectSeries = new JRadioButton("Series");
        ButtonGroup group = new ButtonGroup();
        group.add(selectMovie);
        group.add(selectSeries);
        panelSelectionButtons.add(selectionLabel);
        panelSelectionButtons.add(selectMovie);
        panelSelectionButtons.add(selectSeries);

        selectSeries.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                yearOfDisplayField.setEditable(false);
                durationfield.setEditable(false);
            }
        });

        selectMovie.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                yearOfDisplayField.setEditable(true);
                durationfield.setEditable(true);
            }
        });

        JPanel panelButtons = new JPanel();
        savebutton = new JButton("Save");
        savebutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
        panelButtons.add(savebutton);

        add(panelButtons, BorderLayout.PAGE_END);
        add(mainpanel,BorderLayout.PAGE_END);
        add(panelSelectionButtons,BorderLayout.PAGE_END);
    }
}
