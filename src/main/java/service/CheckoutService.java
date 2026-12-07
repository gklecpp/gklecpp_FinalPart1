package service;

import cart.ShoppingCart;
import discount.DiscountStrategy;
import inventory.InventoryManager;
import java.util.LinkedHashMap;
import java.util.Map;
import model.Order;
import notification.OrderObserver;
import payment.PaymentFactory;
import payment.PaymentProcessor;

public class CheckoutService {
    private final InventoryManager inventory = InventoryManager.getInstance();
    private final Map<Integer, Order> orders = new LinkedHashMap<>();
    private int nextId = 1;
    public Order checkout(String customer, ShoppingCart cart, DiscountStrategy discount, PaymentFactory factory, OrderObserver observer) {
        if (cart.items().isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }
        for (var e : cart.items().entrySet()) {
            if (inventory.getStock(e.getKey().id()) < e.getValue()) {
                throw new IllegalStateException("Insufficient stock: " + e.getKey().name());
            }
        }
        double total = discount.total(cart.subtotal());
        PaymentProcessor processor = factory.createProcessor();
        Order order = new Order.Builder().id(nextId).customer(customer).items(cart.items()).total(total).payment(processor.name()).build();
        if (!processor.pay(total)) {
            throw new IllegalStateException("Payment failed");
        }
        for (var e : cart.items().entrySet()) {
            inventory.reduceStock(e.getKey().id(), e.getValue());
        }
        orders.put(nextId++, order);
        cart.clear();
        order.subscribe(observer);
        order.pay();
        return order;
    }

    public Order getOrder(int id) {
        Order o = orders.get(id);
        if (o == null) {
            throw new IllegalArgumentException("Order not found");
        }
        return o;
    }

    public void cancel(int id) {
        Order o = getOrder(id);
        o.cancel();
        o.items().forEach((p, n) -> inventory.restoreStock(p.id(), n));
    }
}
