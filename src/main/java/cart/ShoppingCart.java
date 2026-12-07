package cart;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import model.Product;

public class ShoppingCart {
    private final Map<Product, Integer> items = new LinkedHashMap<>();
    public void add(Product p, int n) {
        if (p == null || n <= 0) {
            throw new IllegalArgumentException("Invalid item");
        }
        items.merge(p, n, Math::addExact);
    }

    public void remove(Product p, int n) {
        int old = items.getOrDefault(p, 0);
        if (n <= 0 || n > old) {
            throw new IllegalArgumentException("Not enough items in cart");
        }
        if (old == n) items.remove(p);
        else items.put(p, old - n);
    }

    public Map<Product, Integer> items() {
        return Collections.unmodifiableMap(new LinkedHashMap<>(items));
    }

    public double subtotal() {
        return items.entrySet().stream().mapToDouble(e -> e.getKey().price() * e.getValue()).sum();
    }

    public void clear() {
        items.clear();
    }
}
