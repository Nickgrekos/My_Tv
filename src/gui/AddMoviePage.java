package gui;

import api.Admin;
import api.Data;
import api.Movies;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class AddMoviePage extends JDialog {
    JButton savebutton;
    JCheckBox kidsSuitabilityBox;
    Data data;
    Admin account;
    boolean kidsSuitability;
    JPanel mainpanel;

    private ArrayList<String> toArray(String input) {
        ArrayList<String> words = new ArrayList<>();

        // Using regular expression to find words
        Pattern pattern = Pattern.compile("[a-zA-Z-]+");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            String word = matcher.group();
            words.add(word);
        }

        return words;
    }
    public AddMoviePage(JFrame parent, Data data, Admin account, String title){
        super(parent, "Edit content", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        editbuildUI(parent, title);
        pack();
        setVisible(true);
    }
    final private void editbuildUI(JFrame parent,String title) {
        setLayout(new BorderLayout());
        mainpanel = new JPanel(new GridLayout(8, 1));

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField(20);
        titleField.setText(data.getMovies().get(title).getTitle());
        titleField.setEditable(true);
        mainpanel.add(titleLabel);
        mainpanel.add(titleField);

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField(20);
        descriptionField.setText(data.getMovies().get(title).getDescription());
        descriptionField.setEditable(true);
        mainpanel.add(descriptionLabel);
        mainpanel.add(descriptionField);

        JLabel kidsSuitabilityLabel = new JLabel("kids Suitability:");
        kidsSuitabilityBox = new JCheckBox();
        kidsSuitabilityBox.setSelected(data.getMovies().get(title).getIsPgRated());
        mainpanel.add(kidsSuitabilityLabel);
        mainpanel.add(kidsSuitabilityBox);

        kidsSuitabilityBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==kidsSuitabilityBox){
                    if (kidsSuitabilityBox.isSelected())
                        kidsSuitability = true;
                    else
                        kidsSuitability = false;
                }
            }
        });

        JLabel categoryLabel = new JLabel("categorys:");
        JTextField categoryField = new JTextField(20);
        categoryField.setText(data.getMovies().get(title).getCategories().toString());
        categoryField.setEditable(true);
        mainpanel.add(categoryLabel);
        mainpanel.add(categoryField);

        JLabel starsLabel = new JLabel("Staring:");
        JTextField starsField = new JTextField(20);
        starsField.setText(data.getMovies().get(title).getStars().toString());
        starsField.setEditable(true);
        mainpanel.add(starsLabel);
        mainpanel.add(starsField);


        JLabel yearOfDisplayLabel = new JLabel("Year of display:");
        JTextField yearOfDisplayField = new JTextField(20);
        yearOfDisplayField.setText(data.getMovies().get(title).getYearOfDisplay() + "");
        mainpanel.add(yearOfDisplayLabel);
        mainpanel.add(yearOfDisplayField);

        JLabel durationLabel = new JLabel("Duration:");
        JTextField durationfield = new JTextField(20);
        durationfield.setText(data.getMovies().get(title).getYearOfDisplay()+ "");
        mainpanel.add(durationLabel);
        mainpanel.add(durationfield);



        savebutton = new JButton("Save");
        mainpanel.add(savebutton);
        savebutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Movies m = new Movies(titleField.getText(), descriptionField.getText(), kidsSuitability, toArray(categoryField.getText()), toArray(starsField.getText()), Integer.parseInt(yearOfDisplayField.getText()), Integer.parseInt(durationfield.getText()));
                account.deleteMovie(data, title);
                account.addMovie(data, m);
            }
        });

        add(mainpanel,BorderLayout.PAGE_END);
    }



    public AddMoviePage(JFrame parent, Data data, Admin account){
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
        mainpanel = new JPanel(new GridLayout(8, 1));

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField(20);
        titleField.setEditable(true);
        mainpanel.add(titleLabel);
        mainpanel.add(titleField);

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField(20);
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
                    if (kidsSuitabilityBox.isSelected())
                        kidsSuitability = true;
                    else
                        kidsSuitability = false;
                }
            }
        });

        JLabel categoryLabel = new JLabel("categorys:");
        JTextField categoryField = new JTextField(20);
        categoryField.setEditable(true);
        mainpanel.add(categoryLabel);
        mainpanel.add(categoryField);

        JLabel starsLabel = new JLabel("Staring:");
        JTextField starsField = new JTextField(20);
        starsField.setEditable(true);
        mainpanel.add(starsLabel);
        mainpanel.add(starsField);


        JLabel yearOfDisplayLabel = new JLabel("Year of display:");
        JTextField yearOfDisplayField = new JTextField(20);
        mainpanel.add(yearOfDisplayLabel);
        mainpanel.add(yearOfDisplayField);

        JLabel durationLabel = new JLabel("Duration:");
        JTextField durationfield = new JTextField(20);
        mainpanel.add(durationLabel);
        mainpanel.add(durationfield);



        savebutton = new JButton("Save");
        mainpanel.add(savebutton);
        savebutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                    Movies m = new Movies(titleField.getText(), descriptionField.getText(), kidsSuitability, toArray(categoryField.getText()), toArray(starsField.getText()), Integer.parseInt(yearOfDisplayField.getText()), Integer.parseInt(durationfield.getText()));
                    account.addMovie(data, m);
            }
        });

        add(mainpanel,BorderLayout.PAGE_END);
    }
}
