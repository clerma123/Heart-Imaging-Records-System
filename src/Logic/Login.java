package Logic;

import java.util.ArrayList;

public class Login {
    private ArrayList<User> users = new ArrayList<>();

    public User authenticateUser(String userID, String password) {
        for (User user : users) {
            if (user.getUserID().equals(userID) && user.getPassword().equals(password)) {
                return user;
            }
        }

        // returns null if user not found
        return null;
    }

    public void addUser(User newUser) {
        users.add(newUser);
    }
}
