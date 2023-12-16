package api;
import api.Content;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Search {
    public List<Content> search(String title, String type, String protagonist, Boolean isPgRated,String category, Integer minRating) {
        List<Content> results = new ArrayList<>();
        List<Content> mediaList;

        if (Objects.equals(type, "Movie"))
            mediaList = FileManager.readFromFile("Movies.txt"); //searching for a movie
        else if (Objects.equals(type, "Series"))
            mediaList = FileManager.readFromFile("Series.txt"); // searching for a series
        else {
            mediaList = FileManager.readFromFile("Movies.txt");
            mediaList.addAll(FileManager.readFromFile("Series.txt")); // searching both
        }

        for (Content media : mediaList) {
            if (title == null) { //empty title field
                if ((category == null || media.getCategory().contains(category)) && (isPgRated == null || media.getIsPgRated()) && (minRating == null || media.getStars() >= minRating))
                    results.add(media);
            } else if (title.equals(media.getTitle())) {
                results.add(media);
                return results;
            }
        }
        return results;
    }
}
