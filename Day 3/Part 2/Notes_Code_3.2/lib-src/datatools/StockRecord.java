package datatools;

import java.math.BigDecimal;
import java.text.ParseException;

/** A JavaBean: private fields with public getters and setters. */
public class StockRecord {

    private String sku;
    private int quantity;
    private BigDecimal unitPrice;
    private boolean active = true;

    public StockRecord() { }

    public StockRecord(String sku, int quantity, BigDecimal unitPrice) {
        this.sku = sku;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public BigDecimal value() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    /** Parses "SKU;quantity;price". Throws a CHECKED exception for bad input. */
    public static StockRecord parse(String text) throws ParseException {
        String[] parts = text.split(";");
        if (parts.length != 3) {
            throw new ParseException("Expected 3 parts in: " + text, 0);
        }
        try {
            return new StockRecord(parts[0], Integer.parseInt(parts[1]), new BigDecimal(parts[2]));
        } catch (NumberFormatException e) {
            throw new ParseException("Bad number in: " + text, 0);
        }
    }

    @Override
    public String toString() {
        return "StockRecord[" + sku + ", qty=" + quantity + ", price=" + unitPrice + "]";
    }
}
