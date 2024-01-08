package gui;

import api.Content;
import api.Data;
import api.ReviewRating;
import api.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReviewPage extends JDialog {

    private JTextField reviewTextField;
    private JSpinner ratingSpinner;
    private JButton saveButton, cancelButton, deleteButton;
    private Data data;
    private User account;
    private Content selectedContent;
    private  ReviewRating reviewRating;

    public ReviewPage(JFrame parent, Data data, User account, Content selectedContent) {
        super(parent, selectedContent.getTitle(), true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        this.selectedContent = selectedContent;
        this.reviewRating = selectedContent.reviewExists(account.getUsername());
        buildUI(parent);
        pack();
        setVisible(true);
    }

    private void buildUI(JFrame parent) {
        setLayout(new GridLayout(3, 2));

        JPanel panelData = new JPanel(new GridLayout(2, 2));

        reviewTextField = new JTextField(20);
        ratingSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 5, 0.1));

        panelData.add(new JLabel("Review:"));
        panelData.add(reviewTextField);

        panelData.add(new JLabel("Rating:"));
        panelData.add(ratingSpinner);

        add(panelData, BorderLayout.CENTER);

        if (reviewRating != null) { // If a review exists load the existing review/rating content into the fields
            reviewTextField.setText(reviewRating.getReview());
            ratingSpinner.setValue(reviewRating.getRating());
        }
            JPanel panelButtons = new JPanel();
            saveButton = new JButton("Save");
            saveButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (reviewTextField.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                    } else if (reviewTextField.getText().length() > 500) {
                        JOptionPane.showMessageDialog(null, "Review should be 500 characters or less", "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        if (reviewRating == null) {
                            account.reviewRatingAdd(data, selectedContent.getTitle(), new ReviewRating(reviewTextField.getText(), ((Number) ratingSpinner.getValue()).floatValue(),  account.getFirstName()));
                        } else {
                            account.setReviewsRatings(data, selectedContent.getTitle(), new ReviewRating(reviewTextField.getText(), ((Number) ratingSpinner.getValue()).floatValue(), account.getFirstName()));
                        }
                    }

                        dispose();
                    }

            });
            panelButtons.add(saveButton);

            deleteButton = new JButton("Delete");
            deleteButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this review?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);

                    if (confirm == JOptionPane.YES_OPTION) {
                        account.reviewRatingDelete(data, selectedContent.getTitle());
                        dispose();
                    }
                }
            });
            panelButtons.add(deleteButton);

            cancelButton = new JButton("Cancel");
            cancelButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    dispose();
                }
            });
            panelButtons.add(cancelButton);

            add(panelButtons, BorderLayout.PAGE_END);

    }
}



