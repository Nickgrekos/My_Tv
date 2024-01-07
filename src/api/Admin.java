package api;

public class Admin extends Accounts{

    public void addMovie(Data data, Movies aMovie){
        data.movieAdd(aMovie);
    }
    public void addSeries(Data data, Series aSeries){
        data.seriesAdd(aSeries);
    }


    /*
    public void editSeasonReleaseYear(Data data, String SeriesTitle, int seasonNumber, int newReleaseYear){
        for (Series s: data.getSeries()){
            if (s.getTitle().equals(SeriesTitle)){
                for (Season season: s.getSeasonList()) {
                    if (season.getSeasonNumber() == seasonNumber) {
                        season.setReleaseYear(newReleaseYear);
                        break;
                    }
                }
            }
        }
    }
    public void editSeasonEpisodeList(Data data, String SeriesTitle, int seasonNumber, ArrayList<Episode> newEpisodeList){
        for (Series s: data.getSeries()){
            if (s.getTitle().equals(SeriesTitle)){
                for (Season season: s.getSeasonList()) {
                    if (season.getSeasonNumber() == seasonNumber) {
                        season.setEpisodes(newEpisodeList);
                        break;
                    }
                }
            }
        }
    }

    public void editEpisodeDuration(Data data, String SeriesTitle, int seasonNumber, int oldDuration, int newDuration){
        for (Series s: data.getSeries()){
            if (s.getTitle().equals(SeriesTitle)){
                for (Season season: s.getSeasonList()) {
                    if (season.getSeasonNumber() == seasonNumber) {
                        for (Episode ep : season.getEpisodes()) {
                            if (ep.getDuration() == oldDuration) {
                                ep.setDuration(newDuration);
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    public void editSeasonNumber(Data data, String SeriesTitle, int oldNumber, int newNumber){
        for (Series s: data.getSeries()){
            if (s.getTitle().equals(SeriesTitle)) {
                for (Season season : s.getSeasonList()){
                    if (season.getSeasonNumber() == oldNumber) {
                        season.setSeasonNumber(newNumber);
                        break;
                    }
                }
            }
        }
    }


    public void editSeriesTitle(Data data, String oldTitle, String newTitle){
        for (Series s: data.getSeries()){
            if (s.getTitle().equals(oldTitle)){
                s.setTitle(newTitle);
                break;
            }
        }
    }
    public void editMovieTitle(Data data, String oldTitle, String newTitle){
        if (data.getMovies().containsKey(oldTitle)){
            data.getMovies().get(oldTitle).setTitle(newTitle);
        }
        //else movie doesnt exist
    }


    public void editMovieDescription(Data data, String title, String newDescription){
        if (data.getMovies().containsKey(title)){
            data.getMovies().get(title).setDescription(newDescription);
        }
        //else movie doesnt exist
    }

    public void editSeriesDescription(Data data, String title, String newDescription){
        if (data.getSeries().containsKey(title)){
            data.getSeries().get(title).setDescription(newDescription);
        }
        //else movie doesnt exist
    }

    public void editMovieKidsSuitability(Data data, String title, boolean kidsSuitability){
        for (Movies m: data.getMovies()){
            if (m.getTitle().equals(title)){
                m.setIsPgRated(kidsSuitability);
                break;
            }
        }
    }

    public void editSeriesKidsSuitability(Data data, String title, boolean kidsSuitability){
        for (Series s: data.getSeries()){
            if (s.getTitle().equals(title)){
                s.setIsPgRated(kidsSuitability);
                break;
            }
        }
    }

    public void editMovieCategorys(Data data, String title, ArrayList<String> updatedCategorys){
        for (Movies m: data.getMovies()){
            if (m.getTitle().equals(title)){
                m.setCategorys(updatedCategorys);
                break;
            }
        }
    }
    public void editSeriesCategorys(Data data, String title, ArrayList<String> updatedCategorys){
        for (Series s: data.getSeries()){
            if (s.getTitle().equals(title)){
                s.setCategorys(updatedCategorys);
                break;
            }
        }
    }

    public void editMovieStars(Data data, String title, ArrayList<String> updatedstars){
        for (Movies m: data.getMovies()){
            if (m.getTitle().equals(title)){
                m.setStars(updatedstars);
                break;
            }
        }
    }

    public void editSeriesStars(Data data, String title, ArrayList<String> updatedstars){
        for (Series s: data.getSeries()){
            if (s.getTitle().equals(title)){
                s.setStars(updatedstars);
                break;
            }
        }
    }

    public void editMovieYearOfDisplay(Data data, String title, int updatedYear){
        for (Movies m: data.getMovies()){
            if (m.getTitle().equals(title)){
                m.setYearOfDisplay(updatedYear);
                break;
            }
        }
    }

    public void editMovieDuration(Data data, String title, int updateDuration){
        for (Movies m: data.getMovies()){
            if (m.getTitle().equals(title)){
                m.setDuration(updateDuration);
                break;
            }
        }
    }



    //pithanon na xreiastei na petaei exeption otan den briskei thn seira
    public boolean addSeason(Data data, String seriesTitle, Season aSeason){
        ArrayList<Series> series = data.getSeries();
        for (Series s : series){
            if (seriesTitle.equals(s.getTitle())){
               s.addSeason(aSeason);
               data.deleteSeries(s.getTitle());
               data.seriesAdd(s);
               return true;
            }
        }
        return false;
    }
    //pithanon na xreiastei na petaei exeption otan den briskei thn seira
    public boolean addEpisode(Data data, String seriesTitle, int seasonNumber, Episode anEpisode){
        ArrayList<Series> series = data.getSeries();
        for (Series s : series){
            if (seriesTitle.equals(s.getTitle())){
                ArrayList<Season> seasonList = new ArrayList<>(s.getSeasonList());
                for (Season season : seasonList){
                    if (season.getSeasonNumber() == seasonNumber){
                        season.addEpisode(anEpisode);
                        return true;
                    }
                }
            }
        }
        return false;
    }

     */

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
