package api;
import java.awt.*;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class User extends Accounts {
    String firstName, lastName;
    ArrayList<String> favorites;
    HashMap<Content, String> ratings;

    public User(String username, String password, String firstName, String lastName) {
        super(username, password);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public static boolean userExists(String username) {
        ArrayList<User> userList = FileManager.readFromFile("Users.txt");

        for (User users : userList)
            if (Objects.equals(users.getUsername(), username))
                return true;
        return false;
    }
}
