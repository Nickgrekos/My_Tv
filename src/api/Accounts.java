package api;
import java.io.Serializable;

public class Accounts implements Serializable {
    public String username, password;

    public Accounts(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
}
