import java.util.*;
import java.util.Random;

public class MarketData {
    private Map<String, Stock> stocks;
    private Random random;

    public MarketData() {
        stocks = new HashMap<>();
        random = new Random();
        initializeStocks();
    }

    // Add this getter method
    public Map<String, Stock> getStocks() {
        return new HashMap<>(stocks); // Return a copy for encapsulation
    }

    // Add this setter method to load stocks from persistence
    public void setStocks(Map<String, Stock> stocks) {
        this.stocks = new HashMap<>(stocks);
    }

    private void initializeStocks() {
        stocks.put("AAPL", new Stock("AAPL", "Apple Inc.", 150.00));
        stocks.put("GOOGL", new Stock("GOOGL", "Alphabet Inc.", 2800.00));
        stocks.put("MSFT", new Stock("MSFT", "Microsoft Corp.", 300.00));
        stocks.put("TSLA", new Stock("TSLA", "Tesla Inc.", 700.00));
        stocks.put("AMZN", new Stock("AMZN", "Amazon.com Inc.", 3300.00));
        stocks.put("NVDA", new Stock("NVDA", "NVIDIA Corp.", 450.00));
        stocks.put("JPM", new Stock("JPM", "JPMorgan Chase", 160.00));
        stocks.put("V", new Stock("V", "Visa Inc.", 220.00));
    }

    public Stock getStock(String symbol) {
        return stocks.get(symbol.toUpperCase());
    }

    public Collection<Stock> getAllStocks() {
        return stocks.values();
    }

    public Map<String, Stock> getStocksMap() {
        return new HashMap<>(stocks);
    }

    public void updateMarketPrices() {
        for (Stock stock : stocks.values()) {
            double changePercent = (random.nextDouble() * 10) - 5;
            double newPrice = stock.getPrice() * (1 + changePercent / 100);
            stock.updatePrice(Math.max(0.01, newPrice));
        }
    }

    public boolean stockExists(String symbol) {
        return stocks.containsKey(symbol.toUpperCase());
    }

    public void simulateMarketActivity() {
        updateMarketPrices();
        System.out.println("Market prices updated with new trading activity!");
    }
}