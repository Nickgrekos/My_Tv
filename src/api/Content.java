package api;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

//αυθαιρετη κλαση περιεχομενου
public abstract class Content implements Serializable {
    private String title, description;
    private boolean isPgRated;
    private ArrayList<String> categorys, stars;
    private float AvgRating;
    private HashMap<String, ReviewRating> reviewRatingList;

    public Content(String title, String description, boolean isPgRated, ArrayList<String> category, ArrayList<String> stars) {
        this.title = title;
        this.categorys = category;
        this.description = description;
        this.isPgRated = isPgRated;
        this.stars = stars;
        updateAvgRating();
        this.reviewRatingList = new HashMap<>();
    }
    private void updateAvgRating(){
        if (getNumberOfRatings()== 0){
            AvgRating = 0;
        }
        else{
            float sum= 0;
            for (String user : reviewRatingList.keySet()){
                sum += reviewRatingList.get(user).getRating();
            }
            AvgRating = sum / getNumberOfRatings();
        }
    }
    public void addReview(String username, ReviewRating reviewRating){
        reviewRatingList.put(username, reviewRating);
        updateAvgRating();
    }

    public void deleteReview(String username){
        reviewRatingList.remove(username);
        updateAvgRating();
    }

    public String toStringReviewRatignList(){
        StringBuilder s = new StringBuilder();
        for (String user : reviewRatingList.keySet()) {
            s.append(reviewRatingList.get(user).getReviewer() + ":\n   ");
            s.append("rating: " + String.valueOf(reviewRatingList.get(user).getRating()) + "\n   ");
            s.append("review: " + reviewRatingList.get(user).getReview());
        }
        return s.toString();
    }


    //setter kai getter gia title
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }


    //setter kai getter gia description
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }


    // setter kai getter gia isPgrated
    public boolean getIsPgRated() {
        return isPgRated;
    }
    public void setIsPgRated(boolean isPgRated){
        this.isPgRated = isPgRated;
    }


    //setter kai getter gia category
    public ArrayList<String> getCategorys(){
        return categorys;
    }
    public void setCategorys(ArrayList<String> categorys){
        this.categorys = categorys;
    }

    //setter kai getter gia stars
    public ArrayList<String> getStars(){
        return stars;
    }
    public void setStars(ArrayList<String> stars){
        this.stars = stars;
    }

    //setter-getter for rating
    public void setAvgRating(Integer rating){
        this.AvgRating = rating;
    }

    public float getAvgRating(){
        return AvgRating;
    }

    public int getNumberOfRatings(){
        if (reviewRatingList == null)
            return 0;
        int count=0;
        for (String name : reviewRatingList.keySet()){
            count++;
        }
        return count;
    }

    public float averageRating(Data data) {
        float sum=0;
        int count=0;
        for (User u : data.getUsers())
            if (u.getReviewsRatings().containsKey(title)) {
                sum += u.getReviewsRatings().get(title).getRating();
                count++;
            }
        return sum/count;
    }

}
