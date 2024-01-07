package gui;

import api.*;

import javax.swing.*;

public class Showcase extends JDialog {
    Data data;
    Accounts acount;
    Content content;
    public Showcase(JFrame parent, Data data, Accounts acount, Content content){
        this.acount= acount;
        this.content = content;
        this.data = data;
        //super(parent, "Showcase content",true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        buildUI(parent);
        pack();
        setVisible(true);
    }

    final private void buildUI(JFrame parent){


    }

    private boolean isUser(Accounts acount){
        if ( acount instanceof User ){
           return true;
        }
        else{
            return false;
        }
    }
    private boolean isMovie(Content content){
        if (content instanceof Movies)
            return true;
        else
            return false;
    }

}
