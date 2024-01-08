package api;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Abstract class representing media content.
 * This class includes common attributes and methods for various types of content.
 */
public abstract class Content implements Serializable {
    /**
     * The title of the content.
     */
    private String title;

    /**
     * The description of the content.
     */
    private String description;

    /**
     * Indicates if the content is PG-rated.
     */
    private boolean isPgRated;

    /**
     * List of categories associated with the content.
     */
    private ArrayList<String> categorys;

    /**
     * List protagonists associated with the content.
     */
    private ArrayList<String> stars;

    /**
     * The average rating of the content based on user reviews.
     */
    private float AvgRating;

    /**
     * HashMap containing user reviews and ratings for the content.
     * The key is the username, and the value is the corresponding ReviewRating object.
     */
    private HashMap<String, ReviewRating> reviewRatingList;


    /**
     * Constructor for creating Content objects with specified attributes.
     *
     * @param title       The title of the content.
     * @param description The description of the content.
     * @param isPgRated   Indicates if the content is PG-rated.
     * @param category    The categories associated with the content.
     * @param stars       The protagonists of the content.
     */
    public Content(String title, String description, boolean isPgRated, ArrayList<String> category, ArrayList<String> stars) {
        this.title = title;
        this.categorys = category;
        this.description = description;
        this.isPgRated = isPgRated;
        this.stars = stars;
        updateAvgRating();
        this.reviewRatingList = new HashMap<>();
    }

    private void updateAvgRating() {
        if (getNumberOfRatings() == 0) {
            AvgRating = 0;
        } else {
            float sum = 0;
            for (String user : reviewRatingList.keySet()) {
                sum += reviewRatingList.get(user).getRating();
            }
            AvgRating = sum / getNumberOfRatings();
        }
    }

    /**
     * Adds a review-rating to the content and updates the average rating.
     *
     * @param username      The username of the reviewer.
     * @param reviewRating  The ReviewRating object containing the rating and review.
     */
    public void addReview(String username, ReviewRating reviewRating) {
        reviewRatingList.put(username, reviewRating);
        updateAvgRating();
    }

    /**
     * Deletes a review-rating from the content, updating the average rating.
     *
     * @param username The username of the reviewer whose review is to be deleted.
     */
    public void deleteReview(String username) {
        reviewRatingList.remove(username);
        updateAvgRating();
    }

    /**
     * Gets the title of the content.
     *
     * @return The title of the content.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the content.
     *
     * @param title The new title for the content.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets the description of the content.
     *
     * @return The description of the content.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the content.
     *
     * @param description The new description for the content.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the PG rating status of the content.
     *
     * @return True if the content is PG-rated, false otherwise.
     */
    public boolean getIsPgRated() {
        return isPgRated;
    }

    /**
     * Sets the PG rating status of the content.
     *
     * @param isPgRated The new PG rating status for the content.
     */
    public void setIsPgRated(boolean isPgRated) {
        this.isPgRated = isPgRated;
    }

    /**
     * Gets the list of categories associated with the content.
     *
     * @return The ArrayList of categories.
     */
    public ArrayList<String> getCategories() {
        return categorys;
    }

    /**
     * Gets the list of stars or actors associated with the content.
     *
     * @return The ArrayList of stars or actors.
     */
    public ArrayList<String> getStars() {
        return stars;
    }


    /**
     * Gets the average rating of the content.
     *
     * @return The average rating of the content.
     */
    public float getAvgRating() {
        return AvgRating;
    }

    /**
     * Gets the number of ratings for the content.
     *
     * @return The number of ratings given by users.
     */
    public int getNumberOfRatings() {
        if (reviewRatingList == null)
            return 0;
        int count = 0;
        for (String name : reviewRatingList.keySet()) {
            count++;
        }
        return count;
    }

    /**
     * Gets the review rating list associated with the content.
     *
     * @return The HashMap containing user reviews and ratings.
     */
    public HashMap<String, ReviewRating> getReviewRatingList() {
        return reviewRatingList;
    }

    /**
     * Checks if a review exists for a specific username.
     *
     * @param username The username to check for an existing review.
     * @return The ReviewRating object if the review exists, otherwise null.
     */
    public ReviewRating reviewExists(String username) {
        if (reviewRatingList.containsKey(username))
            return reviewRatingList.get(username);
        return null;
    }
}
