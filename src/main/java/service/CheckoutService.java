package service;

import cart.ShoppingCart;
import discount.DiscountStrategy;
import inventory.InventoryManager;
import model.Order;
import notification.OrderObserver;
import payment.PaymentFactory;
import payment.PaymentProcessor;

import java.util.LinkedHashMap;
import java.util.Map;

public class CheckoutService {

    private final InventoryManager inventory =
            InventoryManager.getInstance();

    private final Map<Integer, Order> orders =
            new LinkedHashMap<>();

    private int nextId = 1;

    public Order checkout(
            String customer,
            ShoppingCart cart,
            DiscountStrategy discount,
            PaymentFactory factory,
            OrderObserver observer) {

        validateCart(cart);

        double total = discount.total(cart.subtotal());

        PaymentProcessor processor = factory.createProcessor();

        Order order = createOrder(
                customer, cart, total, processor);

        processPayment(processor, total);

        updateInventory(cart);

        completeOrder(order, cart, observer);

        return order;
    }

    private void validateCart(ShoppingCart cart) {

        if (cart.items().isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        for (var entry : cart.items().entrySet()) {

            int productId = entry.getKey().id();
            int quantity = entry.getValue();

            if (inventory.getStock(productId) < quantity) {
                throw new IllegalStateException(
                        "Insufficient stock: "
                                + entry.getKey().name());
            }
        }
    }

    private Order createOrder(
            String customer,
            ShoppingCart cart,
            double total,
            PaymentProcessor processor) {

        return new Order.Builder()
                .id(nextId)
                .customer(customer)
                .items(cart.items())
                .total(total)
                .payment(processor.name())
                .build();
    }

    private void processPayment(
            PaymentProcessor processor, double total) {

        if (!processor.pay(total)) {
            throw new IllegalStateException("Payment failed");
        }
    }

    private void updateInventory(ShoppingCart cart) {

        for (var entry : cart.items().entrySet()) {

            inventory.reduceStock(
                    entry.getKey().id(),
                    entry.getValue());
        }
    }

    private void completeOrder(
            Order order,
            ShoppingCart cart,
            OrderObserver observer) {

        orders.put(nextId++, order);

        cart.clear();

        order.subscribe(observer);

        order.pay();
    }

    public Order getOrder(int id) {

        Order order = orders.get(id);

        if (order == null) {
            throw new IllegalArgumentException(
                    "Order not found");
        }

        return order;
    }

    public void cancel(int id) {

        Order order = getOrder(id);

        order.cancel();

        order.items().forEach(
                (product, quantity) ->
                        inventory.restoreStock(
                                product.id(), quantity));
    }
}
