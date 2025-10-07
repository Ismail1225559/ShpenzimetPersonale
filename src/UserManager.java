import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private List<User> users;

    public UserManager() {
        users = new ArrayList<>();
        // Opsionale: shtoni një përdorues të paracaktuar për testim
        users.add(new User("admin", "admin"));
    }

    // Regjistron një përdorues të ri; kthen false nëse username ekziston tashmë
    public boolean registerUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return false; // Përdoruesi ekziston
            }
        }
        users.add(new User(username, password));
        return true;
    }

    // Verifikon kredencialet për login
    public boolean loginUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}
