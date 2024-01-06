package api;
//κλαση επεισοδιο
public class Episode {
    String title;
    int duration;

    public String getTitle() {
        return title;
    }

    public Episode(int minutes){
        duration = minutes;
    }
    public void setDuration(int minutes)
    {
        this.duration = minutes;
    }
    public int getDuration()
    {
        return duration;
    }

    @Override
    public String toString() {
        StringBuilder b = new StringBuilder("title: " + title);
        b.append( " duration:" + duration + "minutes\n");
        return b.toString();
    }
}
