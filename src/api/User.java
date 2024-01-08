package api;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * The User class represents a user account with basic information and favorite content.
 * It extends the Accounts class, which provides username and password fields.
 */
public class User extends Accounts {
    String firstName, lastName;
    ArrayList<Content> favorites;

    /**
     * Constructor for creating a User object with the specified information.
     *
     * @param username  The username for the user account.
     * @param password  The password for the user account.
     * @param firstName The first name of the user.
     * @param lastName  The last name of the user.
     */
    public User(String username, String password, String firstName, String lastName) {
        super(username, password);
        this.firstName = firstName;
        this.lastName = lastName;
        this.favorites = new ArrayList<>();
    }

    /**
     * Getter method to retrieve the first name of the user.
     *
     * @return The first name of the user.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Getter method to retrieve the list of favorite content for the user.
     *
     * @return The list of favorite content.
     */
    public ArrayList<Content> getFavorites() {
        return favorites;
    }

    /**
     * Checks if the specified content is in the user's list of favorites.
     *
     * @param content The content to check.
     * @return True if the content is a favorite, false otherwise.
     */
    public boolean isFavorite(Content content) {
        return favorites.contains(content);
    }

    /**
     * Adds the specified content to the user's list of favorites.
     *
     * @param content The content to add to favorites.
     */
    public void addFavorite(Content content) {
        favorites.add(content);
    }

    /**
     * Removes the specified content from the user's list of favorites.
     *
     * @param content The content to remove from favorites.
     */
    public void removeFavorite(Content content) {
        favorites.remove(content);
    }

    /**
     * Sets the reviews and ratings for a specific content in the provided data.
     * It first deletes existing reviews for the content and then adds the new review.
     *
     * @param data            The data containing movies, series, and users.
     * @param title           The title of the content to set reviews and ratings for.
     * @param newReviewRating The new review and rating for the content.
     */
    public void setReviewsRatings(Data data, String title, ReviewRating newReviewRating) {
        reviewRatingDelete(data, title);
        reviewRatingAdd(data, title, newReviewRating);
    }

    /**
     * Adds a new review and rating for the specified content in the provided data.
     *
     * @param data            The data containing movies, series, and users.
     * @param title           The title of the content to add the review and rating for.
     * @param newReviewRating The new review and rating to add.
     */
    public void reviewRatingAdd(Data data, String title, ReviewRating newReviewRating) {
        if (data.getMovies().containsKey(title)) {
            data.getMovies().get(title).addReview(this.username, newReviewRating);
        } else if (data.getSeries().containsKey(title)) {
            data.getSeries().get(title).addReview(this.username, newReviewRating);
        }
        // else content doesn't exist
    }

    /**
     * Deletes the review and rating for the specified content in the provided data.
     *
     * @param data  The data containing movies, series, and users.
     * @param title The title of the content to delete the review and rating for.
     */
    public void reviewRatingDelete(Data data, String title) {
        if (data.getMovies().containsKey(title)) {
            data.getMovies().get(title).deleteReview(this.username);
        } else if (data.getSeries().containsKey(title)) {
            data.getSeries().get(title).deleteReview(this.username);
        }
        // else content doesn't exist
    }

    /**
     * Static method to check if a user with the given username already exists in the data.
     *
     * @param data     The data containing movies, series, users, admins.
     * @param username The username to check for existence.
     * @return True if the user exists, false otherwise.
     */
    public static boolean userExists(Data data, String username) {
        for (User user : data.getUsers())
            if (user.getUsername().equals(username))
                return true; // User exists

        return false; // User does not exist
    }
}
