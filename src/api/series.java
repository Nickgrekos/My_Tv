package api;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class series extends Content{
    ArrayList<season> seasons;

    public series(String title,  String description, boolean isPgRated, ArrayList<String> category, ArrayList<String> stars, ArrayList<season> seasons) {
        super(title, description,  isPgRated,  category, stars);
        this.seasons = seasons;
        this.save();
    }


    //σωμα της toString (abstract class της Content), θα χρησιμοποιηθει απο την μεθοδο της προβολης
    @Override
    public String toStirng() {
        StringBuilder data = new StringBuilder("title: " + title + "\n");
        if (isPgRated)
            data.append("Is pg rated\n");
        else
            data.append("Is not pg rated\n");
        data.append("categorys:\n   ").append(category).append("\n");
        data.append("staring:\n   ").append(stars).append("\n");
        if (seasons != null){
            for (season s : seasons){
                data.append(s.toString() + "\n");
            }
        }
        return data.toString();
    }
}
