package api;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class representing data storage for movies, series, users, and admins.
 */
public class Data implements Serializable {
    /**
     * HashMap to store movies, where the keys are movie titles (String)
     * and the values are corresponding Movie objects.
     */
    private HashMap<String, Movies> movies;

    /**
     * HashMap to store series, where the keys are series titles (String)
     * and the values are corresponding Series objects.
     */
    private HashMap<String, Series> series;

    /**
     * ArrayList to store user objects representing users in the system.
     */
    private ArrayList<User> users;

    /**
     * ArrayList to store admin objects representing administrators in the system.
     */
    private ArrayList<Admin> admins;

    /**
     * Constructor for creating a Data object with empty collections for movies, series, users, and admins.
     */
    public Data() {
        movies = new HashMap<>();
        series = new HashMap<>();
        users = new ArrayList<>();
        admins = new ArrayList<>();
    }

    /**
     * Adds a new movie to the collection.
     *
     * @param newMovie The movie to be added.
     */
    public void movieAdd(Movies newMovie) {
        movies.put(newMovie.getTitle(), newMovie);
    }

    /**
     * Deletes a movie from the collection based on its title.
     *
     * @param title The title of the movie to be deleted.
     */
    public void deleteMovie(String title) {
        movies.remove(title);
    }

    /**
     * Deletes a series from the collection based on its title.
     *
     * @param title The title of the series to be deleted.
     */
    public void deleteSeries(String title) {
        series.remove(title);
    }

    /**
     * Adds a new series to the collection.
     *
     * @param newSeries The series to be added.
     */
    public void seriesAdd(Series newSeries) {
        series.put(newSeries.getTitle(), newSeries);
    }

    /**
     * Adds a new user to the collection.
     *
     * @param newUser The user to be added.
     */
    public void userAdd(User newUser) {
        users.add(newUser);
    }

    /**
     * Adds a new admin to the collection.
     *
     * @param newAdmin The admin to be added.
     */
    public void adminAdd(Admin newAdmin) {
        admins.add(newAdmin);
    }

    /**
     * Gets the collection of movies.
     *
     * @return The HashMap containing movies.
     */
    public HashMap<String, Movies> getMovies() {
        return movies;
    }

    /**
     * Gets the collection of series.
     *
     * @return The HashMap containing series.
     */
    public HashMap<String, Series> getSeries() {
        return series;
    }

    /**
     * Gets the collection of users.
     *
     * @return The ArrayList containing users.
     */
    public ArrayList<User> getUsers() {
        return users;
    }

    /**
     * Gets the collection of admins.
     *
     * @return The ArrayList containing admins.
     */
    public ArrayList<Admin> getAdmins() {
        return admins;
    }

    /**
     * Saves the current Data object to a file named "data.dat".
     */
    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.dat"))) {
            oos.writeObject(this);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Loads the Data object from a file named "data.dat".
     */
    public void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data.dat"))) {
            Data data = (Data) ois.readObject();
            movies = data.movies;
            series = data.series;
            users = data.users;
            admins = data.admins;
        } catch (FileNotFoundException e) {
            // do nothing
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
