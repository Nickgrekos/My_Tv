package api;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
//αφθερετη κλαση περιεχομενου
public abstract class Content {
    String title;
    String description;
    boolean isPgRated;
    ArrayList<String> category;
    Integer stars;

    public Content(String title,
                   String description,
                   boolean isPgRated,
                   ArrayList<String> category,
                   Integer stars)
    {
        this.title = title;
        this.category = category;
        this.description = description;
        this.isPgRated = isPgRated;
        this.stars = stars;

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
    public Integer getStars(){
        return stars;
    }
    public void setStars(Integer stars){
        this.stars = stars;
    }
}
