package Logic;

public class User {
    private String userID;
    private String password;
    private Role role;

    public User(String userID, String password, Role role) {
        this.userID = userID;
        this.password = password;
        this.role = role;
    }

    public String getUserID() {
        return userID;
    }
    public String getPassword() {
        return password;
    }
    public Role getRole() {
        return role;
    }

    public void authenticate(String userID, String password) {
        System.out.println("I am a " + role.toString());
    }
}
