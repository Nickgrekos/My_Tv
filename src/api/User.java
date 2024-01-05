package api;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class User extends Accounts {
    String firstName, lastName;
    ArrayList<Content> favorites;
    HashMap<String,ReviewRating> reviews_ratings;

    public User(String username, String password, String firstName, String lastName) {
        super(username, password);
        this.firstName = firstName;
        this.lastName = lastName;
        this.favorites = new ArrayList<>();
        this.reviews_ratings = new HashMap<>();
    }

    public ArrayList<Content> getFavorites() { return favorites;}
    public boolean isFavorite(Content content) {return favorites.contains(content);}
    public void addFavorite(Content content) {favorites.add(content);}
    public void removeFavorite(Content content) {favorites.remove(content);}


    public void setReviewsRatings(String title, ReviewRating newReviewRating){
        reviews_ratings.remove(title);
        reviews_ratings.put(title,newReviewRating);
    }
    public ReviewRating reviewExists(Data data,Content selectedContent) {
        if (reviews_ratings.containsKey(selectedContent.getTitle()))
            return reviews_ratings.get(selectedContent.getTitle());
        return null;
    }
    public void reviewRatingAdd(String title, ReviewRating newReviewRating) {
        reviews_ratings.put(title, newReviewRating);
    }
    public void reviewRatingDelete(String title) {reviews_ratings.remove(title);}

    public HashMap<String,ReviewRating> getReviewsRatings() {return reviews_ratings;}


    public static boolean userExists(Data data,String username) {
        for (User user : data.getUsers())
            if (user.getUsername().equals(username))
                return true; // User exists

        return false; // User does not exist
    }
}
