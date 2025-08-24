import java.util.*;

public class UserManager {
    private Map<String, User> users;
    private User currentUser;

    public UserManager() {
        users = new HashMap<>();
        // Create a default demo user
        users.put("demo", new User("demo", "password", 10000.00));
    }

    // Add this getter method
    public Map<String, User> getUsers() {
        return new HashMap<>(users); // Return a copy for encapsulation
    }

    // Add this setter method to load users from persistence
    public void setUsers(Map<String, User> users) {
        this.users = new HashMap<>(users);
    }

    public boolean registerUser(String username, String password, double initialBalance) {
        if (users.containsKey(username)) {
            System.out.println("Username already exists.");
            return false;
        }

        users.put(username, new User(username, password, initialBalance));
        System.out.println("User registered successfully!");
        return true;
    }

    public boolean loginUser(String username, String password) {
        User user = users.get(username);
        if (user != null && user.authenticate(password)) {
            currentUser = user;
            System.out.println("Login successful! Welcome " + username);
            return true;
        }
        System.out.println("Invalid username or password.");
        return false;
    }

    public void logout() {
        if (currentUser != null) {
            System.out.println("Goodbye " + currentUser.getUsername() + "!");
            currentUser = null;
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isUserLoggedIn() {
        return currentUser != null;
    }
}