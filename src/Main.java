import api.episode;
import api.season;
import api.series;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

/**
 * Το πρόγραμμά σας πρέπει να έχει μόνο μία main, η οποία πρέπει να είναι η παρακάτω.
 * <p>
 * <p>
 * ************* ΜΗ ΣΒΗΣΕΤΕ ΑΥΤΗ ΤΗΝ ΚΛΑΣΗ ************
 */
public class Main {
    public static void main(String[] args) throws IOException {
        episode ep1 = new episode(45);
        episode ep2 = new episode(46);

        ArrayList<episode> episodes = new ArrayList<>();
        episodes.add(ep1);
        episodes.add(ep2);

        season s1 = new season(1, 2022, episodes);
        season s2 = new season(1, 2022, episodes);
        ArrayList<season> seasonList = new ArrayList<>();
        seasonList.add(s1);
        seasonList.add(s2);

        ArrayList<String> categoyList = new ArrayList<>();
        categoyList.add("sci-fi");
        categoyList.add("comedy");

        ArrayList<String> stars = new ArrayList<>();
        stars.add("adrew tate");
        stars.add("piedro paskal");
        series mandalorian = new series("mandalorean","adventure in space", false, categoyList, stars, seasonList);



    }

}
