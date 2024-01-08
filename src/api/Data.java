package api;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Data implements Serializable {
    private HashMap<String, Movies> movies;
    private HashMap<String, Series> series;
    private ArrayList<User> users;
    private ArrayList<Admin> admins;

    public Data() {
        movies = new HashMap<>();
        series = new HashMap<>();
        users = new ArrayList<>();
        admins = new ArrayList<>();
    }

    // add
    public void movieAdd(Movies newMovie) {movies.put(newMovie.getTitle(),newMovie);}

    public void deleteMovie(String title){
        movies.remove(title);
    }
    public void deleteSeries(String title){
        series.remove(title);
    }

    public void seriesAdd(Series newSeries) {series.put(newSeries.getTitle(),newSeries);}

    public void userAdd(User newUser) {users.add(newUser);}
    public void adminAdd(Admin newAdmin) {admins.add(newAdmin);}

    // getters
    public HashMap<String, Movies> getMovies() {return movies;}

    public HashMap<String, Series> getSeries() {return series;}

    public ArrayList<User> getUsers() {return users;}

    public ArrayList<Admin> getAdmins() {return admins;}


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

    public void printContent() {
        for (String key : movies.keySet()) {
            System.out.println(key);
        }
    }
}

