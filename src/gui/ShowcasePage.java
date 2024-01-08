package gui;

import api.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ShowcasePage extends JDialog {
    Data data;
    JButton reviewButton, editButton, deleteButton;
    JCheckBox kidsSuitabilityBox, favoriteBox;
    Accounts account;
    Content selectedContent;
    JPanel mainpanel, panelButtons;
    public ShowcasePage(JFrame parent, Data data, Accounts account, Content selectedContent){
        super(parent, selectedContent.getTitle(), true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        this.selectedContent = selectedContent;
        buildUI(parent);
        pack();
        setVisible(true);
    }
    final private void buildUI(JFrame parent) {
        setLayout(new BorderLayout());
        mainpanel = new JPanel(new GridLayout(10, 1));
        mainpanel.setLayout(new BoxLayout(mainpanel, BoxLayout.Y_AXIS));


        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField(20);
        titleField.setText(selectedContent.getTitle());
        titleField.setEditable(false);
        mainpanel.add(titleLabel);
        mainpanel.add(titleField);

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField(20);
        descriptionField.setText(selectedContent.getDescription());
        descriptionField.setEditable(false);
        mainpanel.add(descriptionLabel);
        mainpanel.add(descriptionField);

        JLabel kidsSuitabilityLabel = new JLabel("Kids Suitability:");
        kidsSuitabilityBox = new JCheckBox();
        kidsSuitabilityBox.setSelected(!selectedContent.getIsPgRated());
        kidsSuitabilityBox.setEnabled(false);
        mainpanel.add(kidsSuitabilityLabel);
        mainpanel.add(kidsSuitabilityBox);

        JLabel categoryLabel = new JLabel("Categories:");
        JTextField categoryField = new JTextField(20);
        categoryField.setText(selectedContent.getCategories().toString());
        categoryField.setEditable(false);
        mainpanel.add(categoryLabel);
        mainpanel.add(categoryField);

        JLabel starsLabel = new JLabel("Staring:");
        JTextField starsField = new JTextField(20);
        starsField.setText(selectedContent.getStars().toString());
        starsField.setEditable(false);
        mainpanel.add(starsLabel);
        mainpanel.add(starsField);

        if (selectedContent instanceof Movies) {
            JLabel yearOfDisplayLabel = new JLabel("Year of display:");
            JTextField yearOfDisplayField = new JTextField(20);
            yearOfDisplayField.setText(((Movies)selectedContent).getYearOfDisplay() + "");
            yearOfDisplayField.setEditable(false);
            mainpanel.add(yearOfDisplayLabel);
            mainpanel.add(yearOfDisplayField);

            JLabel durationLabel = new JLabel("Duration:");
            JTextField durationField = new JTextField(20);
            durationField.setText(((Movies)selectedContent).getDuration() + " minutes");
            durationField.setEditable(false);
            mainpanel.add(durationLabel);
            mainpanel.add(durationField);

            if (account instanceof User) {
                JLabel isFavoriteLabel = new JLabel("Favorites:");
                favoriteBox = new JCheckBox();
                //if movie is in users favorites list checks the favorite box
                favoriteBox.setSelected(((User) account).isFavorite(selectedContent));
                mainpanel.add(isFavoriteLabel);
                mainpanel.add(favoriteBox);

                favoriteBox.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (favoriteBox.isSelected()) {
                            ((User) account).addFavorite(selectedContent);
                        } else
                            ((User) account).removeFavorite(selectedContent);
                    }
                });
            }
        }
        else if (selectedContent instanceof Series) {
            for (Season season: ((Series)selectedContent).getSeasonList()){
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

        }

        JLabel revNum = new JLabel("Number of Reviews:");
        JTextField revNumField = new JTextField(20);
        revNumField.setText(String.valueOf(selectedContent.getNumberOfRatings()));
        revNumField.setEditable(false);
        mainpanel.add(revNum);
        mainpanel.add(revNumField);

        JLabel avRat = new JLabel("Average Rating:");
        JTextField avRatField = new JTextField(20);
        revNumField.setText(String.valueOf(selectedContent.getAvgRating()));
        avRatField.setEditable(false);
        mainpanel.add(avRat);
        mainpanel.add(avRatField);

        JLabel rev = new JLabel("Reviews: " );
        mainpanel.add(rev);

        //user reviews
        for (ReviewRating r : selectedContent.getReviewRatingList().values()) {
            JLabel review = new JLabel("[" + r.getReviewer() + " , " + r.getDate() + "]  :  " + r.getReview());
            mainpanel.add(review);
        }

        add(mainpanel, BorderLayout.CENTER);

        panelButtons = new JPanel();

        if (account instanceof User){


            reviewButton = new JButton("Add/Edit Review");
            reviewButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new ReviewPage(parent, data, (User)account, selectedContent);
                }
            });
            panelButtons.add(reviewButton);
        }
        else{
            editButton = new JButton("Edit content");
            editButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new AddMoviePage(parent, data, (Admin) account, selectedContent.getTitle());
                }
            });
            panelButtons.add(editButton);

            deleteButton = new JButton("Delete content");
            mainpanel.add(deleteButton);
            deleteButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    data.deleteMovie(selectedContent.getTitle());
                    deleteButton.setText("deleted");
                    deleteButton.setEnabled(false);
                }
            });
            panelButtons.add(deleteButton);
        }

        add(panelButtons, BorderLayout.PAGE_END);
    }
    /*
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
            reviewButton = new JButton("Add review");
            reviewButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new ReviewPage(parent, data,(User)account, data.getSeries().get(title));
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

     */
}
