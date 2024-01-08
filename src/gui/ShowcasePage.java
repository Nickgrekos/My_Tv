package gui;

import api.Accounts;
import api.Admin;
import api.Content;
import api.Data;

import javax.swing.*;
import java.awt.*;

public class ShowcasePage extends JDialog {
    Data data;
    JCheckBox kidsSuitabilityBox;
    Accounts account;
    JPanel mainpanel;
    Content content;
    public ShowcasePage(JFrame parent, Data data, Admin account, String title){
        super(parent, "Add content", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        if (data.getMovies().containsKey(title))
            showMovieUI(parent, title);
        //else
            //showSeriesUI(parent,title);
        pack();
        setVisible(true);
    }
    final private void showMovieUI(JFrame parent,String title) {
        setLayout(new BorderLayout());
        mainpanel = new JPanel(new GridLayout(8, 1));

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField(20);
        titleField.setText(data.getMovies().get(title).getTitle());
        titleField.setEditable(true);
        mainpanel.add(titleLabel);
        mainpanel.add(titleField);

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField(20);
        descriptionField.setText(data.getMovies().get(title).getDescription());
        descriptionField.setEditable(true);
        mainpanel.add(descriptionLabel);
        mainpanel.add(descriptionField);

        JLabel kidsSuitabilityLabel = new JLabel("kids Suitability:");
        kidsSuitabilityBox = new JCheckBox();
        kidsSuitabilityBox.setSelected(data.getMovies().get(title).getIsPgRated());
        kidsSuitabilityBox.setEnabled(false);
        mainpanel.add(kidsSuitabilityLabel);
        mainpanel.add(kidsSuitabilityBox);

        JLabel categoryLabel = new JLabel("categorys:");
        JTextField categoryField = new JTextField(20);
        categoryField.setText(data.getMovies().get(title).getCategories().toString());
        categoryField.setEditable(true);
        mainpanel.add(categoryLabel);
        mainpanel.add(categoryField);

        JLabel starsLabel = new JLabel("Staring:");
        JTextField starsField = new JTextField(20);
        starsField.setText(data.getMovies().get(title).getStars().toString());
        starsField.setEditable(true);
        mainpanel.add(starsLabel);
        mainpanel.add(starsField);

        JLabel yearOfDisplayLabel = new JLabel("Year of display:");
        JTextField yearOfDisplayField = new JTextField(20);
        yearOfDisplayField.setText(data.getMovies().get(title).getYearOfDisplay() + "");
        mainpanel.add(yearOfDisplayLabel);
        mainpanel.add(yearOfDisplayField);

        JLabel durationLabel = new JLabel("Duration:");
        JTextField durationfield = new JTextField(20);
        durationfield.setText(data.getMovies().get(title).getYearOfDisplay()+ "");
        mainpanel.add(durationLabel);
        mainpanel.add(durationfield);

        add(mainpanel,BorderLayout.PAGE_END);
    }
}
