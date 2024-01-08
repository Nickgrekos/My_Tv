package api;

import java.util.ArrayList;

/**
 * The Movies class represents a movie content with additional attributes such as
 * the year of display and duration. It extends the Content class, inheriting
 * basic content information such as title, description, rating, categories, and stars.
 */
public class Movies extends Content {

    private int yearOfDisplay, duration;

    /**
     * Constructor for creating a Movies object with the specified information.
     *
     * @param title        The title of the movie.
     * @param description  The description of the movie.
     * @param isPgRated    A boolean indicating whether the movie is PG-rated.
     * @param category     The list of categories associated with the movie.
     * @param stars        The list of stars featured in the movie.
     * @param yearOfDisplay The year in which the movie was released or displayed.
     * @param duration     The duration of the movie in minutes.
     */
    public Movies(String title, String description, boolean isPgRated, ArrayList<String> category,
                  ArrayList<String> stars, int yearOfDisplay, int duration) {
        super(title, description, isPgRated, category, stars);
        this.yearOfDisplay = yearOfDisplay;
        this.duration = duration;
    }

    /**
     * Getter method to retrieve the year in which the movie was released or displayed.
     *
     * @return The year of display for the movie.
     */
    public int getYearOfDisplay() {
        return yearOfDisplay;
    }

    /**
     * Getter method to retrieve the duration of the movie in minutes.
     *
     * @return The duration of the movie.
     */
    public int getDuration() {
        return duration;
    }


}
