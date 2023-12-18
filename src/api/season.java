package api;

import java.util.ArrayList;

//  κλαση σεζον
public class season {
    int seasonNumber;
    int releaseYear;
    ArrayList<episode> episodes;

    public season(int seasonNumber, int releaseYear, ArrayList<episode> episodes){
        this.episodes = episodes;
        this.seasonNumber = seasonNumber;
        this.releaseYear = releaseYear;
    }

    @Override
    public String toString() {
        StringBuilder data = new StringBuilder("season No" + seasonNumber + "\n   release year: " + releaseYear + "\n   episodes:\n");
        int i = 1;
        for (episode p: episodes){
            data.append("      " + i + "o duration: ");
            data.append(p.toString());
            i++;
        }
        return data.toString();
    }
}
