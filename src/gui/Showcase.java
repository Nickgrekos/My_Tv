package gui;

import api.*;

public class Showcase{
    Data data;
    Accounts acount;



    public Showcase(Data data, Accounts acount, Content aContent){
        if ( acount instanceof User ){
            if (aContent instanceof Movies)
                new ShowcaseMovieToUser(data, (User)acount, (Movies)aContent);
            else
                showcaseSeriesToUser(data, aContent);
        }
        else{
            if (aContent instanceof Movies)
                showcaseMovieToAdmin(data, aContent);
            else
                showcaseSeriesToAdmin(data, aContent);
        }
    }
    public void showcaseMovieToAdmin(Data data, Content aContent){

    }

    public void showcaseSeriesToAdmin(Data data, Content aContent){

    }
    public void showcaseSeriesToUser(Data data, Content aContent){

    }




}
