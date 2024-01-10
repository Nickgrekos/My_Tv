import api.*;
import gui.*;

import java.io.File;
import java.util.ArrayList;

/**
 * Το πρόγραμμά σας πρέπει να έχει μόνο μία main, η οποία πρέπει να είναι η παρακάτω.
 * <p>
 * <p>
 * ************* ΜΗ ΣΒΗΣΕΤΕ ΑΥΤΗ ΤΗΝ ΚΛΑΣΗ ************
 */
public class Main {


    public static void main(String[] args) {
        Data data;
        data = new Data();

        File file = new File("data.dat");
        if (file.exists()) {
            // Load data from the file if it exists
            data.loadFromFile();
            System.out.println("Data loaded from existing file.");
        } else {
            System.out.println("No existing data file found. Initializing data base.");
            Admin newAdmin1 = new Admin("admin1","password1");
            User newUser1 = new User("user1","password1", "first_name#1","useropoulos");
            Admin newAdmin2 = new Admin("admin2","password2");
            User newUser2 = new User("user2","password2", "firs_name#2","useropoulos");
            data.adminAdd(newAdmin1);
            data.adminAdd(newAdmin2);
            data.userAdd(newUser1);
            data.userAdd(newUser2);

            //1st movie
            ArrayList<String> m1Category = new ArrayList<>();
            m1Category.add("sci-fi");
            m1Category.add("drama");
            m1Category.add("adventure");
            m1Category.add("dystopian");
            ArrayList<String> m1Stars = new ArrayList<>();
            m1Stars.add("Matthew McConaughey");
            m1Stars.add("Anne Hathaway");
            m1Stars.add("Jessica Chastain");
            m1Stars.add("Michael Caine");
            String m1Description = "In the near future, humanity is facing extinction following a global famine caused by ecocide.[8] Cooper's family, which includes his children, Tom and Murph, and his father-in-law Donald, survive by pursuing farming, much like most of humanity. One evening after a dust storm, Cooper discovers a gravitational anomaly inside Murph's bedroom, which creates patterns of falling particles. The pattern resolves into GPS coordinates, which leads Cooper and Murph to a secret NASA facility.";
            Movies movie1 = new Movies("Interstellar",m1Description,true, m1Category, m1Stars,2014,1769);
            data.movieAdd(movie1);

            // 2nd movie
            ArrayList<String> m2Category = new ArrayList<>();
            m2Category.add("action");
            m2Category.add("adventure");
            m2Category.add("fantasy");
            m2Category.add("sci-fi");
            ArrayList<String> m2Stars = new ArrayList<>();
            m2Stars.add("Robert Downey Jr.");
            m2Stars.add("Chris Hemsworth");
            m2Stars.add("Mark Ruffalo");
            m2Stars.add("Chris Evans");
            String m2Description = "The Avengers, a group of superheroes, must come together to stop the powerful villain Thanos from collecting all six Infinity Stones and unleashing their destructive power upon the universe.";
            Movies movie2 = new Movies("Avengers: Infinity War", m2Description, true, m2Category, m2Stars, 2018, 149);
            data.movieAdd(movie2);

            // 3rd movie
            ArrayList<String> m3Category = new ArrayList<>();
            m3Category.add("animation");
            m3Category.add("adventure");
            m3Category.add("comedy");
            ArrayList<String> m3Stars = new ArrayList<>();
            m3Stars.add("Tom Hanks");
            m3Stars.add("Tim Allen");
            m3Stars.add("Joan Cusack");
            m3Stars.add("Kelsey Grammer");
            String m3Description = "Woody, Buzz Lightyear, and the rest of Andy's toys embark on a new adventure when a toy collector kidnaps Woody. Buzz Lightyear and the other toys set out on a mission to rescue Woody and bring him back home.";
            Movies movie3 = new Movies("Toy Story 2", m3Description, true, m3Category, m3Stars, 1999, 92);
            data.movieAdd(movie3);

            // 4th movie
            ArrayList<String> m4Category = new ArrayList<>();
            m4Category.add("drama");
            m4Category.add("crime");
            m4Category.add("thriller");
            ArrayList<String> m4Stars = new ArrayList<>();
            m4Stars.add("Morgan Freeman");
            m4Stars.add("Brad Pitt");
            m4Stars.add("Kevin Spacey");
            m4Stars.add("Gwyneth Paltrow");
            String m4Description = "Two detectives, a rookie and a veteran, hunt a serial killer who uses the seven deadly sins as his motives. The investigation leads them to uncover disturbing and dark truths about human nature.";
            Movies movie4 = new Movies("Se7en", m4Description, false, m4Category, m4Stars, 1995, 127);
            data.movieAdd(movie4);

            // 5th movie
            ArrayList<String> m5Category = new ArrayList<>();
            m5Category.add("sci-fi");
            m5Category.add("action");
            m5Category.add("adventure");
            m5Category.add("fantasy");
            ArrayList<String> m5Stars = new ArrayList<>();
            m5Stars.add("Harrison Ford");
            m5Stars.add("Mark Hamill");
            m5Stars.add("Carrie Fisher");
            m5Stars.add("Alec Guinness");
            String m5Description = "In a galaxy far, far away, a young farm boy named Luke Skywalker joins forces with a group of rebels to stop the evil Empire and its sinister plans, including the construction of a planet-destroying space station known as the Death Star.";
            Movies movie5 = new Movies("Star Wars: Episode IV - A New Hope", m5Description, true, m5Category, m5Stars, 1977, 121);
            data.movieAdd(movie5);

            newUser1.addFavorite(movie1);
            newUser2.addFavorite(movie5);

            newUser1.reviewRatingAdd(data,"Avengers: Infinity War", new ReviewRating("best superhero movie",4.5f,"user1"));
            newUser2.reviewRatingAdd(data,"Avengers: Infinity War", new ReviewRating("good plot",4f,"user2"));

            newUser1.reviewRatingAdd(data,"Interstellar", new ReviewRating("blew my mind",4f,"user1"));
            newUser2.reviewRatingAdd(data,"Interstellar", new ReviewRating("still crying",3f,"user2"));

            newUser1.reviewRatingAdd(data,"Toy Story 2", new ReviewRating("cool movie",4f,"user1"));
            newUser2.reviewRatingAdd(data,"Toy Story 2", new ReviewRating("good animation",3.8f,"user2"));

            newUser1.reviewRatingAdd(data,"Se7en", new ReviewRating("verry scarry",4.5f,"user1"));
            newUser2.reviewRatingAdd(data,"Se7en", new ReviewRating("thrilling",3.2f,"user2"));

            newUser1.reviewRatingAdd(data,"Star Wars: Episode IV - A New Hope", new ReviewRating("my favorite star wars movie",4.8f,"user1"));
            newUser2.reviewRatingAdd(data,"Star Wars: Episode IV - A New Hope", new ReviewRating("thrilling",4.1f,"user2"));

            data.saveToFile();
        }

        new StartPage();
    }
}




