import java.io.Serializable;
import java.util.Date;

public class Transaction implements Serializable {
    private String symbol;
    private String type;
    private int quantity;
    private double price;
    private double totalAmount;
    private Date timestamp;

    public Transaction(String symbol, String type, int quantity, double price, double totalAmount) {
        this.symbol = symbol;
        this.type = type;
        this.quantity = quantity;
        this.price = price;
        this.totalAmount = totalAmount;
        this.timestamp = new Date();
    }

    public String getSymbol() { return symbol; }
    public String getType() { return type; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public double getTotalAmount() { return totalAmount; }
    public Date getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format("[%s] %s %d %s @ $%.2f - Total: $%.2f",
                timestamp, type, quantity, symbol, price, totalAmount);
    }
}