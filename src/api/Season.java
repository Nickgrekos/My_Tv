package api;

import java.util.ArrayList;

//  κλαση σεζον
public class Season {
    int seasonNumber;
    int releaseYear;
    ArrayList<Episode> episodes;

    public int getSeasonNumber(){ return seasonNumber;}

    public void setSeasonNumber(int newNumber){seasonNumber = newNumber;}

    public int getReleaseYear(){ return releaseYear;}

    public void setReleaseYear(int releaseYear){this.releaseYear = releaseYear;}

    public ArrayList<Episode> getEpisodes(){return episodes;}

    public void setEpisodes(ArrayList<Episode> episodes){this.episodes = episodes;}

    public void addEpisode(Episode anEpisode){ episodes.add(anEpisode);}

    //pithanon na xreiastei na petaei exeption an den eiparxei to episodeio
    public void deleteEpisode(String episodeTitle){
        for (Episode e: episodes){
            if (e.getTitle().equals(episodeTitle))
                episodes.remove(e);
        }
    }

    public Season(int seasonNumber, int releaseYear, ArrayList<Episode> Episodes){
        this.episodes = Episodes;
        this.seasonNumber = seasonNumber;
        this.releaseYear = releaseYear;
    }
    public Season(){
        seasonNumber = 0;
        releaseYear = 0;
        episodes = new ArrayList<Episode>();
    }

    @Override
    public String toString() {
        StringBuilder data = new StringBuilder("Season No" + seasonNumber + "\n   release year: " + releaseYear + "\n   Episodes:\n");
        int i = 1;
        for (Episode p: episodes){
            data.append("      " + i + "o duration: ");
            data.append(p.toString());
            i++;
        }
        return data.toString();
    }
}
