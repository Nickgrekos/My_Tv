package api;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ReviewRating implements Serializable {
    String review,date;
    float rating;
    String reviewer;

    public ReviewRating(String review, float rating, String reviewer) {
        this.review = review;
        this.rating = rating;
        this.date = getCurrentDate();
        this.reviewer = reviewer;
    }
    public String getReviewer(){
        return reviewer;
    }
    

    public void setReview(String review) {this.review = review;}
    public String getReview() {return review;}

    public void setRating(float rating) {this.rating = rating;}
    public float getRating() {return rating;}

    public String getDate() { return date;}

    public String getCurrentDate() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return currentDate.format(formatter);
    }

}
