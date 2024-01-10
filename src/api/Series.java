package api;

import java.util.ArrayList;

/**
 * The Series class represents a series type content with basic information and a list of seasons.
 */

public class Series extends Content{
    ArrayList<Season> seasons;

    /**
     * Constructor for creating a Series object with the specified information.
     * @param title the title of the series
     * @param description the descriprion of the series.
     * @param isPgRated a boolean type veriable that indicates weather or not the content is suitable for kids.
     * @param category a list of categorys (string type) that the content belongs to.
     * @param stars a list of actor names (string type) that are staring in the series.
     * @param Seasons a list of seasons that make up the series.
     */
    public Series(String title, String description, boolean isPgRated, ArrayList<String> category, ArrayList<String> stars, ArrayList<Season> Seasons) {
        super(title, description,  isPgRated,  category, stars);
        this.seasons = Seasons;
    }

    /**
     * adds a season type veriable to the list of season of the series.
     * @param aSeason the season that is added to the series.
     */
    public void addSeason(Season aSeason){
        seasons.add(aSeason);
    }

    /**
     * deletes a season for the list of seasons of the series.
     * @param seasonNumber the number of the season that is going to be deleted.
     */
    public void deleteSeason(int seasonNumber){
        for (Season s: seasons) {
            if (s.getSeasonNumber() == seasonNumber){
                seasons.remove(s);
            }
        }
    }

    /**
     * returns the number of seasons that the series consists of.
     * @return the int number of seasons that exist in the list of seasons of the series.
     */
    public int getNumOfseasons(){
        int i=0;
        for(Season s: seasons){
            i++;
        }
        return i;
    }

    /**
     * gets the list of seasons.
     * @return the array list of the seasons.
     */
    public ArrayList<Season> getSeasonList(){return seasons;}



}
