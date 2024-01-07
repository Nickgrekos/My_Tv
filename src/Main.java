import api.Admin;
import api.Data;
import api.User;
import gui.AddContentPage;
import gui.AdminMenuPage;
import gui.SearchPage;
import gui.UserMenuPage;

import javax.swing.*;

/**
 * Το πρόγραμμά σας πρέπει να έχει μόνο μία main, η οποία πρέπει να είναι η παρακάτω.
 * <p>
 * <p>
 * ************* ΜΗ ΣΒΗΣΕΤΕ ΑΥΤΗ ΤΗΝ ΚΛΑΣΗ ************
 */
public class Main {


    public static void main(String[] args) {
        new AddContentPage(new JFrame(),new Data(),new Admin("bob", "lasex"));
    }
}




