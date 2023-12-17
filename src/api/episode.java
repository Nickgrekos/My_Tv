package api;
//κλαση επεισοδιο
public class episode {
    int duration;
    public episode (int minutes){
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
        return duration + "minutes\n";
    }
}
