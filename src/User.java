import java.io.Serializable;

public class User implements Serializable {
    private String username;
    private String password;
    private Portfolio portfolio;

    public User(String username, String password, double initialBalance) {
        this.username = username;
        this.password = password;
        this.portfolio = new Portfolio(initialBalance);
    }

    public String getUsername() { return username; }
    public Portfolio getPortfolio() { return portfolio; }

    public boolean authenticate(String password) {
        return this.password.equals(password);
    }

    public void changePassword(String newPassword) {
        this.password = newPassword;
    }

    @Override
    public String toString() {
        return String.format("User: %s, Cash Balance: $%.2f",
                username, portfolio.getBalance());
    }
}