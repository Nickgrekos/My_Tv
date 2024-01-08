import api.Admin;
import api.Data;
import api.User;
import gui.*;

import javax.swing.*;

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
        data.loadFromFile();

        Admin newAdmin = new Admin("admin1","password1");
        data.adminAdd(newAdmin);
        data.saveToFile();
        new StartPage();
    }
}




