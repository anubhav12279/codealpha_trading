import java.util.*;

public class PortfolioPerformance {
    private Portfolio portfolio;
    private Map<String, Stock> marketData;

    public PortfolioPerformance(Portfolio portfolio, Map<String, Stock> marketData) {
        this.portfolio = portfolio;
        this.marketData = marketData;
    }

    public double getCurrentValue() {
        return portfolio.getTotalValue(marketData);
    }

    public double getTotalReturn() {
        return portfolio.getTotalGainLoss(marketData);
    }

    public double getTotalReturnPercent() {
        return portfolio.getTotalGainLossPercent(marketData);
    }

    public Map<String, Double> getAssetAllocation() {
        Map<String, Double> allocation = new HashMap<>();
        double totalValue = getCurrentValue();

        // Cash allocation
        double cashPercent = (portfolio.getBalance() / totalValue) * 100;
        allocation.put("CASH", cashPercent);

        // Stock allocations
        for (Map.Entry<String, Integer> entry : portfolio.getHoldings().entrySet()) {
            Stock stock = marketData.get(entry.getKey());
            if (stock != null) {
                double stockValue = entry.getValue() * stock.getPrice();
                double stockPercent = (stockValue / totalValue) * 100;
                allocation.put(entry.getKey(), stockPercent);
            }
        }

        return allocation;
    }

    public List<Transaction> getRecentTransactions(int count) {
        List<Transaction> transactions = portfolio.getTransactionHistory();
        int start = Math.max(0, transactions.size() - count);
        return new ArrayList<>(transactions.subList(start, transactions.size()));
    }

    public void showPerformanceReport() {
        System.out.println("\n=== PORTFOLIO PERFORMANCE REPORT ===");
        System.out.printf("Initial Investment: $%.2f\n", portfolio.getInitialInvestment());
        System.out.printf("Current Value: $%.2f\n", getCurrentValue());
        System.out.printf("Total Return: $%.2f (%.2f%%)\n", getTotalReturn(), getTotalReturnPercent());

        System.out.println("\nAsset Allocation:");
        for (Map.Entry<String, Double> entry : getAssetAllocation().entrySet()) {
            System.out.printf("  %-6s: %.1f%%\n", entry.getKey(), entry.getValue());
        }

        System.out.println("\nRecent Transactions:");
        List<Transaction> recent = getRecentTransactions(5);
        if (recent.isEmpty()) {
            System.out.println("  No transactions yet.");
        } else {
            for (Transaction t : recent) {
                System.out.println("  " + t);
            }
        }
    }
}