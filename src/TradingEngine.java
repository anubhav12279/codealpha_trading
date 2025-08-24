import java.util.*;

public class TradingEngine {
    private MarketData marketData;
    private User currentUser;

    public TradingEngine(MarketData marketData) {
        this.marketData = marketData;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public boolean executeBuyOrder(String symbol, int quantity) {
        if (currentUser == null) {
            System.out.println("No user logged in.");
            return false;
        }

        Stock stock = marketData.getStock(symbol);
        if (stock == null) {
            System.out.println("Stock not found: " + symbol);
            return false;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be positive");
            return false;
        }

        boolean success = currentUser.getPortfolio().buyStock(symbol, quantity, stock.getPrice());
        if (success) {
            System.out.printf("✓ Bought %d shares of %s at $%.2f each\n",
                    quantity, symbol, stock.getPrice());
        } else {
            System.out.println("✗ Failed to buy: Insufficient funds");
        }
        return success;
    }

    public boolean executeSellOrder(String symbol, int quantity) {
        if (currentUser == null) {
            System.out.println("No user logged in.");
            return false;
        }

        Stock stock = marketData.getStock(symbol);
        if (stock == null) {
            System.out.println("Stock not found: " + symbol);
            return false;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be positive");
            return false;
        }

        boolean success = currentUser.getPortfolio().sellStock(symbol, quantity, stock.getPrice());
        if (success) {
            System.out.printf("✓ Sold %d shares of %s at $%.2f each\n",
                    quantity, symbol, stock.getPrice());
        } else {
            System.out.println("✗ Failed to sell: Not enough shares");
        }
        return success;
    }

    public PortfolioPerformance getPortfolioPerformance() {
        if (currentUser == null) {
            return null;
        }
        return new PortfolioPerformance(currentUser.getPortfolio(), marketData.getStocksMap());
    }
}