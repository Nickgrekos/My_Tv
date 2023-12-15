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
        StringBuilder data = new StringBuilder("season No" + seasonNumber + "\nrelease year: " + releaseYear + "\nepisodes:");
        for (episode p: episodes){
            data.append(p.toString());
        }
        return data.toString();
    }
}
