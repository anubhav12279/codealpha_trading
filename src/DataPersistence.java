import java.io.*;
import java.util.*;

public class DataPersistence {
    private static final String USER_DATA_FILE = "users.dat";
    private static final String MARKET_DATA_FILE = "market_data.dat";

    public void saveUsers(Map<String, User> users) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(USER_DATA_FILE))) {
            oos.writeObject(users);
            System.out.println("User data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving user data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public Map<String, User> loadUsers() {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(USER_DATA_FILE))) {
            return (Map<String, User>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No existing user data found. Starting fresh.");
            return new HashMap<>();
        }
    }

    public void saveMarketData(Map<String, Stock> marketData) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(MARKET_DATA_FILE))) {
            oos.writeObject(marketData);
            System.out.println("Market data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving market data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public Map<String, Stock> loadMarketData() {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(MARKET_DATA_FILE))) {
            return (Map<String, Stock>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No existing market data found. Starting with default stocks.");
            return null;
        }
    }

    public void initializeData(UserManager userManager, MarketData marketData) {
        // Load users if they exist
        Map<String, User> loadedUsers = loadUsers();
        if (loadedUsers != null && !loadedUsers.isEmpty()) {
            userManager.setUsers(loadedUsers); // Use setter instead of direct access
        }

        // Load market data if it exists
        Map<String, Stock> loadedMarketData = loadMarketData();
        if (loadedMarketData != null && !loadedMarketData.isEmpty()) {
            marketData.setStocks(loadedMarketData); // Use setter instead of direct access
        }
    }

    public void saveAllData(UserManager userManager, MarketData marketData) {
        saveUsers(userManager.getUsers()); // Use getter instead of direct access
        saveMarketData(marketData.getStocks()); // Use getter instead of direct access
    }
}