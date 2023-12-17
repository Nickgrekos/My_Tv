package api;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
//αυθαιρετη κλαση περιεχομενου
public abstract class Content implements Serializable {
    String title;
    String description;
    boolean isPgRated;
    ArrayList<String> category;
    ArrayList<String> stars;
    Integer rating;

    public Content(String title,
                   String description,
                   boolean isPgRated,
                   ArrayList<String> category,
                   ArrayList<String> stars,
                   Integer rating)
    {
        this.title = title;
        this.category = category;
        this.description = description;
        this.isPgRated = isPgRated;
        this.stars = stars;
        this.rating = rating;

        try {
            BufferedWriter save = new BufferedWriter(new FileWriter(title + this.getClass().toString().replace("class api","") + ".txt"));
            save.write(this.toStirng());
            save.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    abstract String toStirng();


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
    public ArrayList<String> getCategory() {
        return category;
    }
    public void setCategory(ArrayList<String> category){
        this.category = category;
    }

    //setter kai getter gia stars
    public ArrayList<String> getStars(){
        return stars;
    }
    public void setStars(ArrayList<String> stars){
        this.stars = stars;
    }

    public void setRating(Integer rating){
        this.rating = rating;
    }

    public Integer getRating(){
        return rating;
    }
}
