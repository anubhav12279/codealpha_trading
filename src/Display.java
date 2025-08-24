import java.util.*;

public class Display {
    public static void showMarketData(MarketData marketData) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📊 LIVE MARKET DATA");
        System.out.println("=".repeat(80));
        System.out.printf("%-6s %-20s %-12s %-12s %-12s %-8s\n",
                "Symbol", "Name", "Price", "Change", "Change %", "Volume");
        System.out.println("-".repeat(80));

        for (Stock stock : marketData.getAllStocks()) {
            String changeIcon = stock.getChangeDirection();
            System.out.printf("%-6s %-20s $%-11.2f %s%-10.2f %s%-10.2f %-8d\n",
                    stock.getSymbol(),
                    stock.getName(),
                    stock.getPrice(),
                    changeIcon,
                    Math.abs(stock.getPriceChange()),
                    changeIcon,
                    Math.abs(stock.getPriceChangePercent()),
                    stock.getVolume());
        }
        System.out.println("=".repeat(80));
    }

    public static void showPortfolio(User user, MarketData marketData) {
        if (user == null) {
            System.out.println("No user logged in.");
            return;
        }

        Portfolio portfolio = user.getPortfolio();
        double totalValue = portfolio.getTotalValue(marketData.getStocksMap());

        System.out.println("\n" + "=".repeat(80));
        System.out.println("💼 PORTFOLIO OVERVIEW - " + user.getUsername());
        System.out.println("=".repeat(80));
        System.out.printf("Cash Balance: $%.2f\n", portfolio.getBalance());
        System.out.printf("Total Portfolio Value: $%.2f\n", totalValue);
        System.out.printf("Total Gain/Loss: $%.2f (%.2f%%)\n",
                portfolio.getTotalGainLoss(marketData.getStocksMap()),
                portfolio.getTotalGainLossPercent(marketData.getStocksMap()));

        System.out.println("\nHoldings:");
        System.out.printf("%-6s %-12s %-12s %-12s %-12s\n",
                "Symbol", "Quantity", "Avg Price", "Current", "Value");
        System.out.println("-".repeat(60));

        for (Map.Entry<String, Integer> entry : portfolio.getHoldings().entrySet()) {
            Stock stock = marketData.getStock(entry.getKey());
            if (stock != null) {
                double value = entry.getValue() * stock.getPrice();
                System.out.printf("%-6s %-12d $%-11.2f $%-11.2f $%-11.2f\n",
                        entry.getKey(),
                        entry.getValue(),
                        stock.getPrice(),
                        stock.getPrice(),
                        value);
            }
        }
        System.out.println("=".repeat(80));
    }

    public static void showMainMenu() {
        System.out.println("\n" + "⭐".repeat(40));
        System.out.println("          STOCK TRADING SIMULATOR");
        System.out.println("⭐".repeat(40));
        System.out.println("1. View Market Data");
        System.out.println("2. View Portfolio");
        System.out.println("3. Buy Stock");
        System.out.println("4. Sell Stock");
        System.out.println("5. Portfolio Performance");
        System.out.println("6. Simulate Market Activity");
        System.out.println("7. Login/Register");
        System.out.println("8. Save Data");
        System.out.println("9. Exit");
        System.out.println("⭐".repeat(40));
        System.out.print("Choose an option (1-9): ");
    }

    public static void showLoginMenu() {
        System.out.println("\n" + "🔐".repeat(30));
        System.out.println("        ACCOUNT MANAGEMENT");
        System.out.println("🔐".repeat(30));
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Back to Main Menu");
        System.out.println("🔐".repeat(30));
        System.out.print("Choose an option (1-3): ");
    }
}