package api;

import java.util.ArrayList;

public class Series extends Content{
    ArrayList<Season> seasons;

    public Series(String title, String description, boolean isPgRated, ArrayList<String> category, ArrayList<String> stars, ArrayList<Season> Seasons) {
        super(title, description,  isPgRated,  category, stars);
        this.seasons = Seasons;
    }
    public void addSeason(Season aSeason){
        seasons.add(aSeason);
    }
    // pithanon na xreiastei na petaei exeption stin periptosh pou den uparxei
    public void deleteSeason(int seasonNumber){
        for (Season s: seasons) {
            if (s.getSeasonNumber() == seasonNumber){
                seasons.remove(s);
            }
        }
    }
    public int getNumOfseasons(){
        int i=0;
        for(Season s: seasons){
            i++;
        }
        return i;
    }
    public ArrayList<Season> getSeasonList(){return seasons;}



}
