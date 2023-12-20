package gui;
import api.Content;
import api.Data;
import api.ReviewRating;
import api.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReviewPage extends JFrame {

    private JTextField reviewTextField;
    private JSpinner ratingSpinner;
    private JButton saveButton;
    private JButton editButton;
    private JButton deleteButton;
    private Data data;

    public ReviewPage(Data data, User user,Content selectedContent ) {
        this.data = data;
        setTitle("Review Page");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initFields(data,user,selectedContent);
        addFields();
        setVisible(true);
    }

    private void initFields(Data data,User user,Content selectedContent) {
        reviewTextField = new JTextField(20);
        ratingSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 5, 0.1));
        saveButton = new JButton("Save");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        ReviewRating reviewRating = user.reviewExists(data,selectedContent);

        if (reviewRating != null) {
            // If a review exists load the existing review/rating content into the fields
            reviewTextField.setText(reviewRating.getReview());
            ratingSpinner.setValue(reviewRating.getRating());
            addEditDeleteButtons(data,user,selectedContent.getTitle()); // options to edit or delete existing review
        }
        else
            addSaveButton(data,user,selectedContent.getTitle()); // new review/rating
    }

    private void addFields() {
        setLayout(new GridLayout(3, 2));
        add(new JLabel("Review:"));
        add(reviewTextField);
        add(new JLabel("Rating:"));
        add(ratingSpinner);
    }

    private void addSaveButton(Data data,User user, String title) {
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                user.reviewRatingAdd(data,title, new ReviewRating(reviewTextField.getText(),((Number) ratingSpinner.getValue()).floatValue())); // saving review-rating
                addEditDeleteButtons(data,user,title); //adding option to edit or delete
            }
        });
        add(saveButton);
    }

    private void addEditDeleteButtons(Data data,User user, String title) {
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Enable editing of fields
                reviewTextField.setEditable(true);
                ratingSpinner.setEnabled(true);
                // Disable the Delete button - no delete option when editing
                deleteButton.setEnabled(false);
                // Replace the Edit button with a Save button
                remove(editButton);
                addSaveButton(data,user,title); //save the edit

                revalidate();
                repaint();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Clear content of reviewTextField and set the spinner to 0
                reviewTextField.setText("");
                ratingSpinner.setValue(0.0);
                user.reviewRatingDelete(data,title);

                // After deleting remove Edit & Delete options
                remove(deleteButton);
                remove(editButton);
                addSaveButton(data,user, title); // Add Save option in case of new review-rating

                revalidate();
                repaint();
            }
        });

        // Disable editing of fields initially
        reviewTextField.setEditable(false);
        ratingSpinner.setEnabled(false);

        add(editButton);
        add(deleteButton);
    }

}

