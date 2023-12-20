package api;

public class ReviewRating {
    String review;
    float rating;

    public ReviewRating(String review, float rating) {
        this.review = review;
        this.rating = rating;
    }

    public void setReview(String review) {this.review = review;}
    public String getReview() {return review;}

    public void setRating(float rating) {this.rating = rating;}
    public float getRating() {return rating;}

}
