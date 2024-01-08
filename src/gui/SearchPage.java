package gui;

import api.Accounts;
import api.Content;
import api.Data;
import api.Movies;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SearchPage extends JDialog {
    private JTextField titleField, protagonistField;
    private JRadioButton movieRadioButton, seriesRadioButton, adultYesRadioButton, adultNoRadioButton;
    private JComboBox<String> categoryComboBox;
    private JSpinner ratingSpinner;
    private Accounts account;
    private Data data;

    public SearchPage(JFrame parent, Data data, Accounts account) {
        super(parent, "Search Page", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        buildUI(parent);
        pack();
        setVisible(true);
    }

    private void buildUI(JFrame parent) {
        setLayout(new BorderLayout());

        titleField = new JTextField(20);
        protagonistField = new JTextField(20);
        movieRadioButton = new JRadioButton("Movie");
        seriesRadioButton = new JRadioButton("Series");
        adultYesRadioButton = new JRadioButton("Yes");
        adultNoRadioButton = new JRadioButton("No");
        categoryComboBox = new JComboBox<>(new String[]{null,"Thriller","Drama","Sci-Fi","Comedy","Action"});

        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(movieRadioButton);
        typeGroup.add(seriesRadioButton);

        ButtonGroup adultGroup = new ButtonGroup();
        adultGroup.add(adultYesRadioButton);
        adultGroup.add(adultNoRadioButton);


        SpinnerNumberModel ratingModel = new SpinnerNumberModel(0.0, 0.0, 5.0, 0.1);
        ratingSpinner = new JSpinner(ratingModel);

        JPanel panelData = new JPanel(new GridLayout(7, 2));

        panelData.add(new JLabel("Title:"));
        panelData.add(titleField);

        panelData.add(new JLabel("Type:"));
        JPanel typePanel = new JPanel();
        typePanel.add(movieRadioButton);
        typePanel.add(seriesRadioButton);
        panelData.add(typePanel);

        panelData.add(new JLabel("18+:"));
        JPanel adultPanel = new JPanel();
        adultPanel.add(adultYesRadioButton);
        adultPanel.add(adultNoRadioButton);
        panelData.add(adultPanel);

        panelData.add(new JLabel("Category:"));
        panelData.add(categoryComboBox);

        panelData.add(new JLabel("Protagonist:"));
        panelData.add(protagonistField);

        panelData.add(new JLabel("Minimum Rating:"));
        panelData.add(ratingSpinner);

        add(panelData, BorderLayout.CENTER);

        JPanel panelButtons = new JPanel();

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch(parent);
            }
        });
        panelButtons.add(searchButton);
        add(panelButtons, BorderLayout.PAGE_END);
    }



    private void performSearch(JFrame parent) {
        String title = titleField.getText();
        boolean isMovie = movieRadioButton.isSelected();
        boolean isSeries = seriesRadioButton.isSelected();
        boolean yesAdult = adultYesRadioButton.isSelected();
        boolean noAdult = adultNoRadioButton.isSelected();
        String category = (String) categoryComboBox.getSelectedItem();
        String protagonist = protagonistField.getText();
        float minRating = ((Number) ratingSpinner.getValue()).floatValue();

        System.out.println("Title: " + title.isEmpty());
        System.out.println("Is Movie: " + isMovie);
        System.out.println("Is Series: " + isSeries);
        System.out.println("Adult Content: " + (yesAdult ? "Yes" : "No"));
        System.out.println("Category: " + category);
        System.out.println("Protagonist: " + protagonist.isEmpty());
        System.out.println("Minimum Rating: " + minRating);

        ArrayList<Content> result = account.search(data,title,isMovie,isSeries,yesAdult,noAdult,category,protagonist,minRating);

        if (result.isEmpty()) // no results
            JOptionPane.showMessageDialog(this, "No content matches your criteria!", "Error", JOptionPane.ERROR_MESSAGE);
        else
            new ResultPage(parent,data, account, result); // moving to result page


    }


}
