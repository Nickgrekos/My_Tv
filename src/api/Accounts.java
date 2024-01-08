package api;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;

public abstract class Accounts implements Serializable {
    public String username, password;

    public Accounts(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}

    public ArrayList<Content> search(Data data, String title, boolean isMovie, boolean isSeries, boolean yesAdult, boolean noAdult, String category, String protagonist, float minRating) {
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


    // authentication used in Login
    public static Accounts authentication(Data data,String username, String password) {
        for (User users : data.getUsers())
            if (users.getUsername().equals(username) && users.getPassword().equals(password))
                return users; // User account exists

        for (Admin admins : data.getAdmins())
            if (admins.getUsername().equals(username) && admins.getPassword().equals(password))
                return admins; // Admin account exists

        return null; // Account does not exist

    }
}
