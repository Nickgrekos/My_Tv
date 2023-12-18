package api;

import java.io.*;
import java.util.ArrayList;
import java.io.Serializable;

public class Data implements Serializable {
    private ArrayList<Movies> movies;
    private ArrayList<series> series;
    private ArrayList<User> users;
    private ArrayList<admin> admins;

    public Data() {
        movies = new ArrayList<>();
        series = new ArrayList<>();
        users = new ArrayList<>();
        admins = new ArrayList<>();
    }

    public void movieAdd(Movies newMovie) {movies.add(newMovie);}

    public void seriesAdd(series newSeries) {series.add(newSeries);}

    public void userAdd(User newUser) {users.add(newUser);}
    public void adminAdd(User newAdmin) {users.add(newAdmin);}

    public ArrayList<Movies> getMovies() {return movies;}

    public ArrayList<series> getSeries() {return series;}

    public ArrayList<User> getUsers() {return users;}

    public ArrayList<admin> getAdmins() {return admins;}

    public boolean userExists(String username) {
        for (User user : users)
            if (user.getUsername().equals(username))
                return true; // User exists

        return false; // User does not exist
    }


    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.dat"));) {
            oos.writeObject(this);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data.dat"));) {
            Data data = (Data) ois.readObject();
            movies = data.movies;
            series = data.series;
            users = data.users;
            admins = data.admins;
        } catch (FileNotFoundException e) {
            // do nothing
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}

