package gui;

import api.Admin;
import api.Data;
import api.Movies;

import javax.swing.*;
import javax.swing.text.LayoutQueue;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AddContentPage extends JDialog {
    JButton savebutton;
    JRadioButton selectMovie, selectSeries;
    JCheckBox kidsSuitabilityBox;
    Data data;
    Admin account;
    boolean kidsSuitability, isMovie;

    private ArrayList<String> toArray(String input) {
        ArrayList<String> words = new ArrayList<>();

        // Using regular expression to find words
        Pattern pattern = Pattern.compile("[a-zA-Z]+");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            String word = matcher.group();
            words.add(word);
        }

        return words;
    }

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
        JPanel mainpanel = new JPanel(new GridLayout(3, 2));

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField(10);
        titleField.setEditable(true);
        mainpanel.add(titleLabel);
        mainpanel.add(titleField);

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField(10);
        descriptionField.setEditable(true);
        mainpanel.add(descriptionLabel);
        mainpanel.add(descriptionField);

        JLabel kidsSuitabilityLabel = new JLabel("kids Suitability:");
        kidsSuitabilityBox = new JCheckBox();
        mainpanel.add(kidsSuitabilityLabel);
        mainpanel.add(kidsSuitabilityBox);

        kidsSuitabilityBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==kidsSuitabilityBox){
                    if (kidsSuitabilityBox.isEnabled())
                        kidsSuitability = true;
                    else
                        kidsSuitability = false;
                }
            }
        });

        JLabel categoryLabel = new JLabel("categorys:");
        JTextField categoryField = new JTextField(10);
        categoryField.setEditable(true);
        mainpanel.add(categoryLabel);
        mainpanel.add(categoryField);

        JLabel starsLabel = new JLabel("Staring:");
        JTextField starsField = new JTextField(10);
        starsField.setEditable(true);
        mainpanel.add(starsLabel);
        mainpanel.add(starsField);


        JLabel yearOfDisplayLabel = new JLabel("Year of display:");
        JTextField yearOfDisplayField = new JTextField(10);
        mainpanel.add(yearOfDisplayLabel);
        mainpanel.add(yearOfDisplayField);

        JLabel durationLabel = new JLabel("Duration:");
        JTextField durationfield = new JTextField(10);
        mainpanel.add(durationLabel);
        mainpanel.add(durationfield);



        JLabel selectionLabel = new JLabel("Select the type of content");
        selectMovie = new JRadioButton("Movie");
        selectSeries = new JRadioButton("Series");
        ButtonGroup group = new ButtonGroup();
        group.add(selectMovie);
        group.add(selectSeries);

        mainpanel.add(selectionLabel);
        mainpanel.add(selectMovie);
        mainpanel.add(selectSeries);

        selectSeries.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                yearOfDisplayField.setEditable(false);
                durationfield.setEditable(false);
                isMovie = false;
            }
        });

        selectMovie.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                yearOfDisplayField.setEditable(true);
                durationfield.setEditable(true);
                isMovie = true;
            }
        });



        savebutton = new JButton("Save");
        savebutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()== savebutton){
                    if (isMovie) {
                        Movies m = new Movies(titleField.getText(), descriptionField.getText(), kidsSuitability, toArray(categoryField.getText()), toArray(starsField.getText()), Integer.parseInt(yearOfDisplayField.getText()), Integer.parseInt(durationfield.getText()));
                        account.addMovie(data, m);
                    }
                    else {

                    }
                }
            }
        });
        mainpanel.add(savebutton);

        add(mainpanel,BorderLayout.PAGE_END);
    }
}
