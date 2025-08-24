import java.io.Serializable;
import java.util.*;

public class Portfolio implements Serializable {
    private double balance;
    private Map<String, Integer> holdings;
    private List<Transaction> transactionHistory;
    private double initialInvestment;

    public Portfolio(double initialBalance) {
        this.balance = initialBalance;
        this.initialInvestment = initialBalance;
        this.holdings = new HashMap<>();
        this.transactionHistory = new ArrayList<>();
    }

    public double getBalance() { return balance; }
    public Map<String, Integer> getHoldings() { return new HashMap<>(holdings); }
    public List<Transaction> getTransactionHistory() { return new ArrayList<>(transactionHistory); }
    public double getInitialInvestment() { return initialInvestment; }

    public boolean buyStock(String symbol, int quantity, double price) {
        double totalCost = quantity * price;

        if (totalCost > balance || quantity <= 0) {
            return false;
        }

        balance -= totalCost;
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + quantity);

        transactionHistory.add(new Transaction(
                symbol, "BUY", quantity, price, totalCost
        ));

        return true;
    }

    public boolean sellStock(String symbol, int quantity, double price) {
        int currentQuantity = holdings.getOrDefault(symbol, 0);

        if (currentQuantity < quantity || quantity <= 0) {
            return false;
        }

        double totalRevenue = quantity * price;
        balance += totalRevenue;

        if (currentQuantity == quantity) {
            holdings.remove(symbol);
        } else {
            holdings.put(symbol, currentQuantity - quantity);
        }

        transactionHistory.add(new Transaction(
                symbol, "SELL", quantity, price, totalRevenue
        ));

        return true;
    }

    public int getStockQuantity(String symbol) {
        return holdings.getOrDefault(symbol, 0);
    }

    public double getTotalValue(Map<String, Stock> marketData) {
        double totalValue = balance;
        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
            Stock stock = marketData.get(entry.getKey());
            if (stock != null) {
                totalValue += entry.getValue() * stock.getPrice();
            }
        }
        return totalValue;
    }

    public double getTotalGainLoss(Map<String, Stock> marketData) {
        return getTotalValue(marketData) - initialInvestment;
    }

    public double getTotalGainLossPercent(Map<String, Stock> marketData) {
        return initialInvestment != 0 ? (getTotalGainLoss(marketData) / initialInvestment) * 100 : 0;
    }
}