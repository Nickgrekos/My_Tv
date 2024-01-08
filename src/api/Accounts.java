package api;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Abstract class representing all types of accounts.
 */
public abstract class Accounts implements Serializable {
    /**
     * The username of the account.
     */
    public String username;
    /**
     * The password of the account.
     */
    public String password;

    /**
     * Constructor for creating an Accounts object with a given username and password.
     *
     * @param username The username for the account.
     * @param password The password for the account.
     */
    public Accounts(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Gets the username of the account.
     *
     * @return The username of the account.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username of the account.
     *
     * @param username The new username for the account.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Gets the password of the account.
     *
     * @return The password of the account.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password of the account.
     *
     * @param password The new password for the account.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Searches for content based on specified criteria.
     *
     * @param data The data object containing information about available content.
     * @param title The title to search for (can be empty for any title).
     * @param isMovie Indicates if only movies should be considered in the search.
     * @param isSeries Indicates if only series should be considered in the search.
     * @param yesAdult Indicates if adult content should be included in the search.
     * @param noAdult Indicates if adult content should be excluded in the search.
     * @param category The category to search for (can be null for any category).
     * @param protagonist The protagonist to search for (can be empty for any protagonist).
     * @param minRating The minimum rating for content to be included in the results.
     * @return List of content matching the specified criteria.
     */
    public ArrayList<Content> search(Data data, String title, boolean isMovie, boolean isSeries,
                                     boolean yesAdult, boolean noAdult, String category, String protagonist,
                                     float minRating) {
        ArrayList<Content> results = new ArrayList<>();
        ArrayList<Content> mediaList = new ArrayList<>();
        Boolean isPgRated;

        if (yesAdult) // 18+ movie
            isPgRated = true;
        else if (noAdult) // age-appropriate movie
            isPgRated = false;
        else // all movies - checklist was empty
            isPgRated = null;

        if (isMovie) // only movies
            mediaList.addAll(data.getMovies().values());
        else if (isSeries) // only series
            mediaList.addAll(data.getSeries().values());
        else { // all content - checklist was empty
            mediaList.addAll(data.getMovies().values());
            mediaList.addAll(data.getSeries().values());
        }

        for (Content media : mediaList) {
            if ((title.isEmpty() || media.getTitle().equals(title)) &&
                    (category == null || media.getCategories().contains(category)) &&
                    (isPgRated == null || media.getIsPgRated() == isPgRated) &&
                    (protagonist.isEmpty() || media.getStars().contains(protagonist)) &&
                    (media.getAvgRating() >= minRating)) {
                results.add(media);
            }
        }

        return results;
    }

    /**
     * Performs authentication to check if the provided username and password are valid.
     *
     * @param data The data object containing information about users and admins.
     * @param username The username to authenticate.
     * @param password The password to authenticate.
     * @return The authenticated user or admin account, or null if the account does not exist.
     */
    public static Accounts authentication(Data data, String username, String password) {
        for (User users : data.getUsers())
            if (users.getUsername().equals(username) && users.getPassword().equals(password))
                return users; // User account exists

        for (Admin admins : data.getAdmins())
            if (admins.getUsername().equals(username) && admins.getPassword().equals(password))
                return admins; // Admin account exists

        return null; // Account does not exist
    }
}
