package gui;

import api.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//incomplete
public class AddSeriesPage extends JDialog{
    int i;
    JButton savebutton;
    JCheckBox kidsSuitabilityBox;
    Data data;
    Admin account;
    boolean kidsSuitability;
    ArrayList<Season> sList;
    JPanel mainpanel;
    int numOfSeasons, numOfEpisodes;
    ArrayList<Episode> epList;

    private ArrayList<String> toArray(String input) {
        ArrayList<String> words = new ArrayList<>();

        // Using regular expression to find words
        Pattern pattern = Pattern.compile("[a-zA-Z-]+");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            String word = matcher.group();
            words.add(word);
        }

        return words;
    }

    public AddSeriesPage(JFrame parent, Data data, Admin account, int numOfSeasons, int numOfEpisodes){
        super(parent, "Add content", true);
        setLocation(parent.getX() + 100, parent.getY() + 100);
        this.data = data;
        this.account = account;
        this.numOfSeasons = numOfSeasons;
        this.numOfEpisodes = numOfEpisodes;
        buildUI(parent);
        pack();
        setVisible(true);
    }

    final private void buildUI(JFrame parent) {
        setLayout(new BorderLayout());
        mainpanel = new JPanel(new GridLayout(8, 1));

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField(10);
        titleField.setEditable(true);
        mainpanel.add(titleLabel);
        mainpanel.add(titleField);

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField(10);
        descriptionField.setEditable(true);
        mainpanel.add(descriptionLabel);
        mainpanel.add(descriptionField);

        JLabel kidsSuitabilityLabel = new JLabel("kids Suitability:");
        kidsSuitabilityBox = new JCheckBox();
        mainpanel.add(kidsSuitabilityLabel);
        mainpanel.add(kidsSuitabilityBox);

        kidsSuitabilityBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource()==kidsSuitabilityBox){
                    if (kidsSuitabilityBox.isEnabled())
                        kidsSuitability = true;
                    else
                        kidsSuitability = false;
                }
            }
        });

        JLabel categoryLabel = new JLabel("categorys:");
        JTextField categoryField = new JTextField(10);
        categoryField.setEditable(true);
        mainpanel.add(categoryLabel);
        mainpanel.add(categoryField);

        JLabel starsLabel = new JLabel("Staring:");
        JTextField starsField = new JTextField(10);
        starsField.setEditable(true);
        mainpanel.add(starsLabel);
        mainpanel.add(starsField);

        for (i=0; i< numOfSeasons; i++){
            sList = new ArrayList<>();
            JLabel releaseYearLabel = new JLabel("season no." + (i+1) + " release year:");
            JTextField releaseYearField = new JTextField(10);
            mainpanel.add(releaseYearLabel);
            mainpanel.add(releaseYearField);

            for (int j = 0; j < numOfEpisodes; j++) {

                JLabel epDurationLabel = new JLabel("episode no." + (j+1) + " duration:");
                JTextField epDurationField = new JTextField(10);
                mainpanel.add(epDurationLabel);
                mainpanel.add(epDurationField);

                savebutton = new JButton("Save episode no." + (i+1));
                savebutton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        Episode ep = new Episode(Integer.parseInt(epDurationField.getText()));
                        epList.add(ep);
                    }
                });
                mainpanel.add(savebutton);
            }
            savebutton = new JButton("Save season no." + (i+1));
            savebutton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Season s = new Season(i+1, Integer.parseInt(releaseYearField.getText()), epList);
                    sList.add(s);
                    epList.clear();
                }
            });
            mainpanel.add(savebutton);
        }

        savebutton = new JButton("Save");
        savebutton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Series series = new Series(titleField.getText(), descriptionField.getText(), kidsSuitability, toArray(categoryField.getText()), toArray(starsField.getText()), sList);
                account.addSeries(data, series);
                savebutton.setEnabled(false);
            }
        });
        mainpanel.add(savebutton);

        add(mainpanel,BorderLayout.PAGE_END);
    }
}
