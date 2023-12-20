package api;
import java.util.ArrayList;

public class Movies extends Content {

    private int yearOfDisplay, duration;

    public Movies(String title, String description, boolean isPgRated, ArrayList<String> category, ArrayList<String> stars, Integer rating, int yearOfDisplay, int duration) {
        super(title, description, isPgRated, category, stars, rating);
        this.yearOfDisplay = yearOfDisplay;
        this.duration = duration;
    }

    // setter-getter for yearOfDisplay
    public int getYearOfDisplay() {return yearOfDisplay;}

    public void setYearOfDisplay(int yearOfDisplay) {this.yearOfDisplay = yearOfDisplay;}

    //setter-getter for duration
    public int getDuration() {return duration;}

    public void setDuration(int duration) {this.duration = duration;}

    @Override
    String toStirng() {
        return null;
    }
}


