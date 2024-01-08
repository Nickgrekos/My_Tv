package gui;

import api.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ShowcaseMovieToUser extends JDialog  {
/*
    Data data;
    JRadioButton addToFavoritesButton;
    JTextField addReviewField;
    User user;
    Movies movie;
    JTextField addRatingfield;
    JButton submitButton;
    JTextField getAddRatingfield;
    private JSpinner ratingSpinner;

    public ShowcaseMovieToUser(Data data, User user, Movies movie){
        this.data = data;
        this.user = user;
        this.movie = movie;
        setTitle("Showcase " + movie.getTitle());
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(15, 2));

        addToFavoritesButton = new JRadioButton("favorite");
        if (user.getFavorites().contains(movie.getTitle()))
            addToFavoritesButton.setSelected(true);
        else
            addToFavoritesButton.setSelected(false);
        addToFavoritesButton.addActionListener(this);
        this.add(addToFavoritesButton);

        JLabel addReviewLabel = new JLabel("add your review:");
        addReviewField = new JTextField();
        addReviewField.setEditable(true);
        this.add(addReviewLabel);
        this.add(addReviewField);

        JLabel addRatingLabel = new JLabel("Add your rating (1-5)");
        SpinnerNumberModel ratingModel = new SpinnerNumberModel(0.0, 0.0, 5.0, 0.1);
        ratingSpinner = new JSpinner(ratingModel);
        this.add(addRatingLabel);
        this.add(ratingSpinner);


        submitButton = new JButton("Submit Review");
        submitButton.addActionListener(this);
        this.add(submitButton);



        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField(movie.getTitle());
        titleField.setEditable(false);
        this.add(titleLabel);
        this.add(titleField);

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField(movie.getDescription());
        descriptionField.setEditable(false);
        this.add(descriptionLabel);
        this.add(descriptionField);

        JLabel kidsSuitabilityLabel = new JLabel("kids Suitability:");
        JTextField kidsSuitabilityField = new JTextField();
        if (movie.getIsPgRated())
            kidsSuitabilityField.setText("true");
        else
            kidsSuitabilityField.setText("false");
        kidsSuitabilityField.setEditable(false);
        this.add(kidsSuitabilityLabel);
        this.add(kidsSuitabilityField);

        JLabel starsLabel = new JLabel("Staring:");
        JTextField starsField = new JTextField();
        starsField.setEditable(false);
        this.add(starsLabel);
        this.add(starsField);

        JLabel ratingLabel = new JLabel("Rating:");
        JTextField ratingField = new JTextField(String.valueOf(movie.getAvgRating()));
        ratingField.setEditable(false);
        this.add(ratingLabel);
        this.add(ratingField);

        JLabel numOfRatingsLabel = new JLabel("Number of ratings:");
        JTextField numOfRatirgsField = new JTextField(String.valueOf(movie.getNumberOfRatings()));
        numOfRatirgsField.setEditable(false);
        this.add(numOfRatingsLabel);
        this.add(numOfRatirgsField);

        JLabel reviewsLabel = new JLabel("Reviews:");
        JTextField reviewsField = new JTextField(movie.toStringReviewRatignList());
        JScrollPane scrollPane = new JScrollPane(reviewsField);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        reviewsField.setEditable(false);
        this.add(reviewsLabel);
        this.add(scrollPane);

        JLabel yearOfDisplayLabel = new JLabel("Year of display:");
        JTextField yearOfDisplayField = new JTextField(movie.getYearOfDisplay());
        yearOfDisplayField.setEditable(false);
        this.add(yearOfDisplayLabel);
        this.add(yearOfDisplayField);

        JLabel durationLabel = new JLabel("Duration:");
        JTextField durationfield = new JTextField(String.valueOf(movie.getDuration()));
        durationfield.setEditable(false);
        this.add(durationLabel);
        this.add(durationfield);


        this.pack();
        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==addToFavoritesButton && addToFavoritesButton.isEnabled()){
            user.addFavorite(movie);
        }
        if (e.getSource()==addToFavoritesButton && addToFavoritesButton.isDisplayable()){
            user.removeFavorite(movie);
        }
        if (e.getSource()== submitButton){
            float rating = ((Number) ratingSpinner.getValue()).floatValue();
            ReviewRating r = new ReviewRating(addReviewField.getText(), rating, user.getFirstName());
            user.setReviewsRatings(data, movie.getTitle(), r);
        }
    }

 */
    Data data;
    Accounts account;
    Content selectedContent;

    public ShowcaseMovieToUser(JFrame parent, Data data, Accounts account, Content selectedContent) {
        super(parent, "Display Page", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        this.selectedContent = selectedContent;
        buildUI(parent);
        pack();
        setVisible(true);
    }

    private void buildUI(JFrame parent) {
        JPanel panelData = new JPanel(new GridLayout(7, 2));

        // common info
        JLabel title = new JLabel("Title: " + selectedContent.getTitle());
        JLabel desc = new JLabel("Description: " + selectedContent.getDescription());
        JLabel minor = new JLabel("18+: " + (selectedContent.getIsPgRated() ? "Yes" : "No"));
        JLabel cat = new JLabel("Categories: " + selectedContent.getCategories());
        JLabel stars = new JLabel("Protagonists: " + selectedContent.getStars());
        panelData.add(title);
        panelData.add(desc);
        panelData.add(minor);
        panelData.add(cat);
        panelData.add(stars);

        if (selectedContent instanceof Movies) { //extra movie info
            JLabel year = new JLabel("Year: " + ((Movies)selectedContent).getYearOfDisplay());
            JLabel duration = new JLabel("Duration: " + ((Movies)selectedContent).getDuration());
            panelData.add(year);
            panelData.add(duration);
        }
        else if (selectedContent instanceof  Series) {}

        //reviews - ratings
        JLabel revNum = new JLabel("Number of Review: " + selectedContent.getNumberOfRatings());
        JLabel avRat = new JLabel("Average Rating: " + selectedContent.getAvgRating());
        JLabel rev = new JLabel("Reviews: " );
        panelData.add(revNum);
        panelData.add(avRat);
        panelData.add(rev);

        //user reviews
        for (ReviewRating r : selectedContent.getReviewRatingList().values()) {
            JLabel review = new JLabel("[" + r.getReviewer() + " , " + r.getDate() + "] " + r.getReview());
            panelData.add(review);
        }

        add(panelData, BorderLayout.CENTER);


        JPanel panelButtons = new JPanel();
        if (account instanceof User) { //User Buttons

            JButton searchButton = new JButton("Write/Edit Review");
            searchButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new ReviewPage(parent, data, (User)account,selectedContent, selectedContent.reviewExists(account.getUsername()));
                }
            });
            panelButtons.add(searchButton);
        }
        else if (account instanceof Admin) {
            //add delete & edit

        }
        add(panelButtons, BorderLayout.PAGE_END);

    }
}
