public class User {
    private String username;
    private String password; // Në një aplikacion real, fjalëkalimet duhet të ruhen si hash!

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
