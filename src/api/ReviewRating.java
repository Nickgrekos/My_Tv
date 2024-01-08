package api;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a review and rating made by a user for a selected content.
 */
public class ReviewRating implements Serializable {

    /** The text of the review. */
    String review;

    /** The date when the review was submitted. */
    String date;

    /** The numerical rating given in the review. */
    float rating;

    /** The reviewer's name associated with the review. */
    String reviewer;

    /**
     * Constructor for creating a ReviewRating object with a review, rating, and reviewer.
     *
     * @param review The text of the review.
     * @param rating The numerical rating given in the review.
     * @param reviewer The reviewer's name associated with the review.
     */
    public ReviewRating(String review, float rating, String reviewer) {
        this.review = review;
        this.rating = rating;
        this.date = getCurrentDate();
        this.reviewer = reviewer;
    }

    /**
     * Gets the reviewer's name associated with the review.
     *
     * @return The reviewer's name.
     */
    public String getReviewer() {
        return reviewer;
    }

    /**
     * Sets the text of the review.
     *
     * @param review The new text of the review.
     */
    public void setReview(String review) {
        this.review = review;
    }

    /**
     * Gets the text of the review.
     *
     * @return The text of the review.
     */
    public String getReview() {
        return review;
    }

    /**
     * Sets the numerical rating given in the review.
     *
     * @param rating The new numerical rating.
     */
    public void setRating(float rating) {
        this.rating = rating;
    }

    /**
     * Gets the numerical rating given in the review.
     *
     * @return The numerical rating.
     */
    public float getRating() {
        return rating;
    }

    /**
     * Gets the date when the review was submitted.
     *
     * @return The date in the format "dd/MM/yyyy".
     */
    public String getDate() {
        return date;
    }

    /**
     * Gets the current date in the format "dd/MM/yyyy".
     *
     * @return The current date.
     */
    public String getCurrentDate() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return currentDate.format(formatter);
    }
}
