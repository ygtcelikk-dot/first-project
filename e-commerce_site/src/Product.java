public class Product {
    private String productName;
    private double price;
    private int stockQuantity;
    private int itemId;

    public Product(String productName, double price, int stockQuantity, int itemId) {
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.itemId = itemId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public int getItemId() {
        return itemId;
    }

    @Override
    public String toString() {
        return productName + " (ID: " + itemId + ") - Price: $" + price + ", Stock: " + stockQuantity;
    }
}
