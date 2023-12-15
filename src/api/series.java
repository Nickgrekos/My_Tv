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
    }


    //σωμα της toString (abstract class της Content), θα χρησιμοποιηθει απο την μεθοδο της προβολης
    @Override
    public String toStirng() {
        String data = "title: " + title + "\n";
        if (isPgRated)
            data = data + "Is pg rated";
        else
            data = data + "Is not pg rated\n";
        data += "categorys:\n   " + category + "\n";
        data += "staring:\n   " + stars + "\n";
        //data += seasons;
        return data;
    }
}
