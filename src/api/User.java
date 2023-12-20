package api;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class User extends Accounts {
    String firstName, lastName;
    ArrayList<String> favorites;
    HashMap<String,ReviewRating> reviews_ratings;

    public User(String username, String password, String firstName, String lastName) {
        super(username, password);
        this.firstName = firstName;
        this.lastName = lastName;
        this.favorites = new ArrayList<>();
        this.reviews_ratings = new HashMap<>();
    }

    public void setReviewsRatings(String title,String review,float rating){
        reviews_ratings.put(title,new ReviewRating(review,rating));
    }

    public HashMap<String,ReviewRating> getReviewsRatings() {return reviews_ratings;}

    public static boolean userExists(Data data,String username) {
        for (User user : data.getUsers())
            if (user.getUsername().equals(username))
                return true; // User exists

        return false; // User does not exist
    }

    public ReviewRating reviewExists(Data data,Content selectedContent) {
        for (User u : data.getUsers())
            if (username.equals(u.getUsername()))
                if (u.getReviewsRatings().containsKey(selectedContent.getTitle()))
                    return u.getReviewsRatings().get(selectedContent.getTitle()); //return the existing review/rating

        return null; // No review/rating
    }


    public void reviewRatingAdd(Data data,String title, ReviewRating newReviewRating) {
        for (User u : data.getUsers())
            if (username.equals(u.getUsername())) // find user
                u.getReviewsRatings().put(title,newReviewRating); // add the review and rating
    }

    public void reviewRatingDelete(Data data,String title) {
        for (User u : data.getUsers())
            if (username.equals(u.getUsername())) // find user
                u.getReviewsRatings().remove(title); // delete review-rating of given title
    }




}
