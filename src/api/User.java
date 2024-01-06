package api;

import java.util.ArrayList;
import java.util.HashMap;

public class User extends Accounts {
    String firstName, lastName;
    ArrayList<Content> favorites;
    HashMap<String,ReviewRating> reviews_ratings;

    public String getFirstName(){return firstName;}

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


    public void setReviewsRatings(Data data, String title, ReviewRating newReviewRating){
        reviewRatingDelete(data, title);
        reviewRatingAdd(data, title, newReviewRating);
    }
    public ReviewRating reviewExists(Data data,Content selectedContent) {
        if (reviews_ratings.containsKey(selectedContent.getTitle()))
            return reviews_ratings.get(selectedContent.getTitle());
        return null;
    }
    public void reviewRatingAdd(Data data, String title, ReviewRating newReviewRating) {
        reviews_ratings.put(title, newReviewRating);
        if (data.getMovies().containsKey(title)){
            data.getMovies().get(title).addReview(this.username, newReviewRating);
        }
        else if(data.getSeries().containsKey(title)){
            data.getSeries().get(title).addReview(this.username, newReviewRating);
        }
        //else content doesnt exist
    }
    public void reviewRatingDelete(Data data, String title) {
        reviews_ratings.remove(title);
        if (data.getMovies().containsKey(title)){
            data.getMovies().get(title).deleteReview(this.username);
        }
        else if(data.getSeries().containsKey(title)){
            data.getSeries().get(title).deleteReview(this.username);
        }
        //else content doesnt exist
    }

    public HashMap<String,ReviewRating> getReviewsRatings() {return reviews_ratings;}


    public static boolean userExists(Data data,String username) {
        for (User user : data.getUsers())
            if (user.getUsername().equals(username))
                return true; // User exists

        return false; // User does not exist
    }
}
