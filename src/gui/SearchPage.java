package gui;

import api.Accounts;
import api.Content;
import api.Data;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SearchPage extends JFrame {
    private JTextField titleField, protagonistField;
    private JRadioButton movieRadioButton, seriesRadioButton, adultYesRadioButton, adultNoRadioButton;
    private JComboBox<String> categoryComboBox;
    private JSpinner ratingSpinner;
    private Data data;

    public SearchPage(Data data, Accounts account) {
        this.data = data;
        setTitle("Search Page");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initFields();
        addFields(data,account);

        // Display the frame
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initFields() {
        titleField = new JTextField(20);
        protagonistField = new JTextField(20);
        movieRadioButton = new JRadioButton("Movie");
        seriesRadioButton = new JRadioButton("Series");
        adultYesRadioButton = new JRadioButton("Yes");
        adultNoRadioButton = new JRadioButton("No");
        categoryComboBox = new JComboBox<>(new String[]{"","Thriller","Drama","Sci-Fi","Comedy","Action"});

        // Create button groups
        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(movieRadioButton);
        typeGroup.add(seriesRadioButton);

        ButtonGroup adultGroup = new ButtonGroup();
        adultGroup.add(adultYesRadioButton);
        adultGroup.add(adultNoRadioButton);

        // Create spinner for minimum rating
        SpinnerNumberModel ratingModel = new SpinnerNumberModel(0.0, 0.0, 5.0, 0.1);
        ratingSpinner = new JSpinner(ratingModel);
    }

    private void addFields(Data data,Accounts account) {
        setLayout(new GridLayout(7, 2));

        add(new JLabel("Title:"));
        add(titleField);

        add(new JLabel("Type:"));
        JPanel typePanel = new JPanel();
        typePanel.add(movieRadioButton);
        typePanel.add(seriesRadioButton);
        add(typePanel);

        add(new JLabel("18+:"));
        JPanel adultPanel = new JPanel();
        adultPanel.add(adultYesRadioButton);
        adultPanel.add(adultNoRadioButton);
        add(adultPanel);

        add(new JLabel("Category:"));
        add(categoryComboBox);

        add(new JLabel("Protagonist:"));
        add(protagonistField);

        add(new JLabel("Minimum Rating:"));
        add(ratingSpinner);

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch(data,account);
            }
        });
        add(searchButton);
    }

    private void performSearch(Data data,Accounts account) {
        String title = titleField.getText();
        boolean isMovie = movieRadioButton.isSelected();
        boolean isSeries = seriesRadioButton.isSelected();
        boolean yesAdult = adultYesRadioButton.isSelected();
        boolean noAdult = adultNoRadioButton.isSelected();
        String category = (String) categoryComboBox.getSelectedItem();
        String protagonist = protagonistField.getText();
        float minRating = ((Number) ratingSpinner.getValue()).floatValue();

        ArrayList<Content> result = account.search(data,title,isMovie,isSeries,yesAdult,noAdult,category,protagonist,minRating);

        if (result.isEmpty()) // no results
            JOptionPane.showMessageDialog(this, "No content matches your criteria!", "Error", JOptionPane.ERROR_MESSAGE);
        else
            //new ResultPage(...); // moving to result page


    }


}
