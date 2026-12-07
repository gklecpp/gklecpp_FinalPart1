package inventory;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import model.Product;

/**
 * Singleton: one shared inventory instance for the entire application.
 */
public final class InventoryManager {
    private static final InventoryManager INSTANCE = new InventoryManager();
    private final Map<Integer, Product> products = new LinkedHashMap<>();
    private final Map<Integer, Integer> stock = new HashMap<>();
    private InventoryManager() {
    }

    public static InventoryManager getInstance() {
        return INSTANCE;
    }

    public void addProduct(Product p, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative stock");
        }
        products.put(p.id(), p);
        stock.put(p.id(), n);
    }

    public Product getProduct(int id) {
        return products.get(id);
    }

    public int getStock(int id) {
        return stock.getOrDefault(id, 0);
    }

    public boolean reduceStock(int id, int n) {
        if (n <= 0 || getStock(id) < n) {
            return false;
        }
        stock.put(id, getStock(id) - n);
        return true;
    }

    public void restoreStock(int id, int n) {
        if (!products.containsKey(id) || n <= 0) {
            throw new IllegalArgumentException("Invalid restock");
        }
        stock.put(id, Math.addExact(getStock(id), n));
    }

    public void displayProducts() {
        products.values().forEach(p -> System.out.printf("%d. %s $%.2f | stock %d%n", p.id(), p.name(), p.price(), getStock(p.id())));
    }
}
