import java.util.HashMap;
import java.util.Map;

public class ShoppingBasket {
    private Map<Product, Integer> items;

    public ShoppingBasket() {
        items = new HashMap<>();
    }

    public void addItem(Product product, int quantity) {
        if (quantity > product.getStockQuantity()) {
            System.out.println("Error: Not enough stock available!");
        } else {
            items.put(product, items.getOrDefault(product, 0) + quantity);
            product.setStockQuantity(product.getStockQuantity() - quantity);
        }
    }

    public void removeItem(Product product, int quantity) {
        if (items.containsKey(product) && items.get(product) >= quantity) {
            items.put(product, items.get(product) - quantity);
            product.setStockQuantity(product.getStockQuantity() + quantity);
            if (items.get(product) == 0) {
                items.remove(product);
            }
        } else {
            System.out.println("Error: Invalid removal request!");
        }
    }

    public void displayBasket() {
        System.out.println("Shopping Basket:");
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            System.out.println(entry.getKey() + " - Quantity: " + entry.getValue());
        }
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }
}
