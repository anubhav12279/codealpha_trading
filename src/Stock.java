import java.io.Serializable;
import java.util.Date;

public class Stock implements Serializable {
    private String symbol;
    private String name;
    private double price;
    private double previousClose;
    private Date lastUpdated;
    private double high;
    private double low;
    private long volume;

    public Stock(String symbol, String name, double initialPrice) {
        this.symbol = symbol;
        this.name = name;
        this.price = initialPrice;
        this.previousClose = initialPrice;
        this.high = initialPrice;
        this.low = initialPrice;
        this.volume = 0;
        this.lastUpdated = new Date();
    }

    // Getters
    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public double getPreviousClose() { return previousClose; }
    public Date getLastUpdated() { return lastUpdated; }
    public double getHigh() { return high; }
    public double getLow() { return low; }
    public long getVolume() { return volume; }

    public void updatePrice(double newPrice) {
        this.previousClose = this.price;
        this.price = newPrice;
        this.high = Math.max(high, newPrice);
        this.low = Math.min(low, newPrice);
        this.volume++;
        this.lastUpdated = new Date();
    }

    public double getPriceChange() {
        return price - previousClose;
    }

    public double getPriceChangePercent() {
        return previousClose != 0 ? ((price - previousClose) / previousClose) * 100 : 0;
    }

    public String getChangeDirection() {
        double change = getPriceChange();
        if (change > 0) return "▲";
        else if (change < 0) return "▼";
        else return "─";
    }

    @Override
    public String toString() {
        return String.format("%s %s: $%.2f (%s%.2f%%)",
                name, symbol, price, getPriceChange() >= 0 ? "+" : "", getPriceChangePercent());
    }
}