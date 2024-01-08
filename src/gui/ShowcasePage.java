package gui;

import api.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ShowcasePage extends JDialog {
    Data data;
    JButton addReviewButton, editButton, deleteButton;
    JCheckBox kidsSuitabilityBox, favoriteBox;
    Accounts account;
    JPanel mainpanel;
    Content content;
    public ShowcasePage(JFrame parent, Data data, Admin account, String title){
        super(parent, "Add content", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        if (data.getMovies().containsKey(title))
            showMovieUI(parent, title);
        else if (data.getSeries().containsKey(title))
            showSeriesUI(parent,title);
        else
            showErrorUI(parent, title);
        pack();
        setVisible(true);
    }
    final private void showMovieUI(JFrame parent,String title) {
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
        kidsSuitabilityBox.setEnabled(false);
        mainpanel.add(kidsSuitabilityLabel);
        mainpanel.add(kidsSuitabilityBox);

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

        if (account instanceof User){
            JLabel isFavoriteLabel = new JLabel("Favorites:");
            favoriteBox = new JCheckBox();
            //if movie is in users favorites list checks the favorite box
            favoriteBox.setSelected(((User) account).getFavorites().contains(data.getMovies().get(title)));
            mainpanel.add(isFavoriteLabel);
            mainpanel.add(favoriteBox);
            favoriteBox.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (favoriteBox.isSelected()){
                        ((User) account).addFavorite(data.getMovies().get(title));
                    }
                    else
                        ((User) account).removeFavorite(data.getMovies().get(title));
                }
            });
            addReviewButton = new JButton("Add review");
            addReviewButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //new AddRebviewPage(parent, data, account, title);
                }
            });
        }
        else{
            editButton = new JButton("Edit content");
            mainpanel.add(editButton);
            editButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new AddMoviePage(parent, data, (Admin) account, title);
                }
            });
            deleteButton = new JButton("delete content");
            mainpanel.add(deleteButton);
            deleteButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    data.deleteMovie(title);
                    deleteButton.setText("deleted");
                    deleteButton.setEnabled(false);
                }
            });
        }

        add(mainpanel,BorderLayout.PAGE_END);
    }
    final private void showSeriesUI(JFrame parent,String title){
        setLayout(new BorderLayout());
        mainpanel = new JPanel(new GridLayout(8, 1));

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField(10);
        titleField.setText(data.getSeries().get(title).getTitle());
        titleField.setEditable(false);
        mainpanel.add(titleLabel);
        mainpanel.add(titleField);

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField(10);
        descriptionField.setText(data.getSeries().get(title).getDescription());
        descriptionField.setEditable(false);
        mainpanel.add(descriptionLabel);
        mainpanel.add(descriptionField);

        JLabel kidsSuitabilityLabel = new JLabel("kids Suitability:");
        kidsSuitabilityBox = new JCheckBox();
        kidsSuitabilityBox.setSelected(data.getSeries().get(title).getIsPgRated());
        kidsSuitabilityBox.setEnabled(false);
        mainpanel.add(kidsSuitabilityLabel);
        mainpanel.add(kidsSuitabilityBox);

        JLabel categoryLabel = new JLabel("categorys:");
        JTextField categoryField = new JTextField(10);
        categoryField.setEditable(false);
        categoryField.setText(data.getSeries().get(title).getCategories().toString());
        mainpanel.add(categoryLabel);
        mainpanel.add(categoryField);

        JLabel starsLabel = new JLabel("Staring:");
        JTextField starsField = new JTextField(10);
        starsField.setText(data.getSeries().get(title).getStars().toString());
        starsField.setEditable(false);
        mainpanel.add(starsLabel);
        mainpanel.add(starsField);

        for (Season season: data.getSeries().get(title).getSeasonList()){
            int i=1;
            JLabel releaseYearLabel = new JLabel("season no." + (i) + " release year:");
            JTextField releaseYearField = new JTextField(10);
            releaseYearField.setText(String.valueOf(season.getReleaseYear()));
            releaseYearField.setEditable(false);
            mainpanel.add(releaseYearLabel);
            mainpanel.add(releaseYearField);

            for (Episode ep: season.getEpisodes()) {
                int j=1;
                JLabel epDurationLabel = new JLabel("episode no." + (j) + " duration:");
                JTextField epDurationField = new JTextField(10);
                epDurationField.setText(String.valueOf(ep.getDuration()));
                epDurationField.setEditable(false);
                mainpanel.add(epDurationLabel);
                mainpanel.add(epDurationField);
                j++;
            }
           i++;
        }

        if (account instanceof User){
            JLabel isFavoriteLabel = new JLabel("Favorites:");
            favoriteBox = new JCheckBox();
            //if movie is in users favorites list checks the favorite box
            favoriteBox.setSelected(((User) account).getFavorites().contains(data.getSeries().get(title)));
            mainpanel.add(isFavoriteLabel);
            mainpanel.add(favoriteBox);
            favoriteBox.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (favoriteBox.isSelected()){
                        ((User) account).addFavorite(data.getSeries().get(title));
                    }
                    else
                        ((User) account).removeFavorite(data.getSeries().get(title));
                }
            });
            addReviewButton = new JButton("Add review");
            addReviewButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new ReviewPage(parent, data,(User)account, data.getSeries().get(title),content.reviewExists(account.getUsername()));
                }
            });
        }
        else{
            editButton = new JButton("Edit content");
            mainpanel.add(editButton);
            editButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    //new AddSeriesPage(parent, data, (Admin) account, title);
                }
            });
            deleteButton = new JButton("delete content");
            mainpanel.add(deleteButton);
            deleteButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    data.deleteSeries(title);
                    deleteButton.setText("deleted");
                    deleteButton.setEnabled(false);
                }
            });
        }

        add(mainpanel,BorderLayout.PAGE_END);
    }
    final private void showErrorUI(JFrame parent,String title){
        setLayout(new BorderLayout());
        mainpanel = new JPanel();
        JLabel titleLabel = new JLabel("Error content with name:"+ title + "not found");
        mainpanel.add(titleLabel);
        add(mainpanel,BorderLayout.PAGE_END);
    }
}
