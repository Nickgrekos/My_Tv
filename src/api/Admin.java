package api;

public class Admin extends Accounts{

    public void addMovie(Data data, Movies aMovie){
        data.movieAdd(aMovie);
    }
    public void addSeries(Data data, Series aSeries){
        data.seriesAdd(aSeries);
    }

    //pithanon na xreiastei na petaei exeption otan den briskei thn tainia
    public void deleteMovie(Data data, String movieTitle){
        data.deleteMovie(movieTitle);
    }

    //pithanon na xreiastei na petaei exeption otan den briskei thn seira
    public void deleteSereries(Data data, String seriesTitle){
        data.deleteSeries(seriesTitle);
    }
    /*
    //pithanon na xreiastei na petaei exeption otan den briskei thn seira
    public void deleteSeason(Data data, String seriesTitle, int seasonNumber){
        ArrayList<Series> series = new ArrayList<>(data.getSeries());
        for (Series s : series){
            if (seriesTitle.equals(s.getTitle())){
                s.deleteSeason(seasonNumber);
                data.deleteSeries(seriesTitle);
                data.seriesAdd(s);
            }
        }
    }

    //pithanon na xreiastei na petaei exeption otan den briskei thn seira
    public void deleteEpisode(Data data,  String seriesTitle, int seasonNumber ,String episodeTitle){
        ArrayList<Series> series = data.getSeries();
        for (Series s : series){
            if (seriesTitle.equals(s.getTitle())){
                ArrayList<Season> seasonList = new ArrayList<>(s.getSeasonList());
                for (Season season : seasonList){
                    if (season.getSeasonNumber() == seasonNumber){
                        season.deleteEpisode(episodeTitle);
                    }
                }
            }
        }
    }

     */

    public Admin(String username, String password) {
        super(username, password);
    }
}
