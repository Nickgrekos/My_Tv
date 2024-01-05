package api;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ReviewRating {
    String review,date;
    float rating;

    public ReviewRating(String review, float rating) {
        this.review = review;
        this.rating = rating;
        this.date = getCurrentDate();
    }

    public void setReview(String review) {this.review = review;}
    public String getReview() {return review;}

    public void setRating(float rating) {this.rating = rating;}
    public float getRating() {return rating;}

    private String getCurrentDate() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return currentDate.format(formatter);
    }

}
