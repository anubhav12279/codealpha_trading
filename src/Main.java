import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize components
        MarketData marketData = new MarketData();
        UserManager userManager = new UserManager();
        TradingEngine tradingEngine = new TradingEngine(marketData);
        DataPersistence dataPersistence = new DataPersistence();

        // Load existing data
        dataPersistence.initializeData(userManager, marketData);

        System.out.println("🚀 Welcome to Java Stock Trading Simulator!");
        System.out.println("   Default demo account: username='demo', password='password'");

        boolean running = true;
        while (running) {
            if (!userManager.isUserLoggedIn()) {
                handleLoginMenu(scanner, userManager, tradingEngine);
            } else {
                Display.showMainMenu();
                int choice = getIntInput(scanner, 1, 9);

                switch (choice) {
                    case 1:
                        Display.showMarketData(marketData);
                        break;
                    case 2:
                        Display.showPortfolio(userManager.getCurrentUser(), marketData);
                        break;
                    case 3:
                        handleBuyStock(scanner, tradingEngine, marketData);
                        break;
                    case 4:
                        handleSellStock(scanner, tradingEngine, marketData);
                        break;
                    case 5:
                        PortfolioPerformance performance = tradingEngine.getPortfolioPerformance();
                        if (performance != null) {
                            performance.showPerformanceReport();
                        }
                        break;
                    case 6:
                        marketData.simulateMarketActivity();
                        Display.showMarketData(marketData);
                        break;
                    case 7:
                        userManager.logout();
                        tradingEngine.setCurrentUser(null);
                        break;
                    case 8:
                        dataPersistence.saveAllData(userManager, marketData);
                        break;
                    case 9:
                        dataPersistence.saveAllData(userManager, marketData);
                        System.out.println("Thank you for trading! Data saved.");
                        running = false;
                        break;
                }
            }
        }
        scanner.close();
    }

    private static void handleLoginMenu(Scanner scanner, UserManager userManager, TradingEngine tradingEngine) {
        boolean inLoginMenu = true;
        while (inLoginMenu && !userManager.isUserLoggedIn()) {
            Display.showLoginMenu();
            int choice = getIntInput(scanner, 1, 3);

            switch (choice) {
                case 1:
                    System.out.print("Username: ");
                    String username = scanner.nextLine();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();
                    if (userManager.loginUser(username, password)) {
                        tradingEngine.setCurrentUser(userManager.getCurrentUser());
                        inLoginMenu = false;
                    }
                    break;
                case 2:
                    System.out.print("New Username: ");
                    String newUsername = scanner.nextLine();
                    System.out.print("New Password: ");
                    String newPassword = scanner.nextLine();
                    System.out.print("Initial Balance: ");
                    double balance = getDoubleInput(scanner);
                    userManager.registerUser(newUsername, newPassword, balance);
                    break;
                case 3:
                    inLoginMenu = false;
                    break;
            }
        }
    }

    private static void handleBuyStock(Scanner scanner, TradingEngine tradingEngine, MarketData marketData) {
        System.out.print("Enter stock symbol to buy: ");
        String symbol = scanner.nextLine().toUpperCase();

        if (!marketData.stockExists(symbol)) {
            System.out.println("Invalid stock symbol. Available stocks:");
            for (Stock stock : marketData.getAllStocks()) {
                System.out.println("  " + stock.getSymbol() + " - " + stock.getName());
            }
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = getIntInput(scanner, 1, Integer.MAX_VALUE);

        tradingEngine.executeBuyOrder(symbol, quantity);
    }

    private static void handleSellStock(Scanner scanner, TradingEngine tradingEngine, MarketData marketData) {
        System.out.print("Enter stock symbol to sell: ");
        String symbol = scanner.nextLine().toUpperCase();

        if (!marketData.stockExists(symbol)) {
            System.out.println("Invalid stock symbol.");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = getIntInput(scanner, 1, Integer.MAX_VALUE);

        tradingEngine.executeSellOrder(symbol, quantity);
    }

    private static int getIntInput(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int input = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.printf("Please enter a number between %d and %d: ", min, max);
            } catch (Exception e) {
                scanner.nextLine(); // Clear invalid input
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    private static double getDoubleInput(Scanner scanner) {
        while (true) {
            try {
                double input = scanner.nextDouble();
                scanner.nextLine(); // Consume newline
                if (input >= 0) {
                    return input;
                }
                System.out.print("Please enter a positive number: ");
            } catch (Exception e) {
                scanner.nextLine(); // Clear invalid input
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}