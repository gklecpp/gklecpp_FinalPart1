package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import notification.OrderObserver;
import state.OrderState;
import state.PendingState;

/**
 * Order owns its state and observers; the nested Builder constructs an order.
 */
public class Order {
    private final int id;
    private final String customer;
    private final Map<Product, Integer> items;
    private final double total;
    private final String payment;
    private OrderState state = new PendingState();
    private final List<OrderObserver> observers = new ArrayList<>();
    private Order(Builder b) {
        id = b.id;
        customer = b.customer;
        items = Map.copyOf(b.items);
        total = b.total;
        payment = b.payment;
    }

    public int id() {
        return id;
    }

    public String customer() {
        return customer;
    }

    public Map<Product, Integer> items() {
        return items;
    }

    public double total() {
        return total;
    }

    public String payment() {
        return payment;
    }

    public String status() {
        return state.name();
    }

    public void subscribe(OrderObserver o) {
        observers.add(Objects.requireNonNull(o));
    }

    private void change(OrderState next) {
        state = next;
        observers.forEach(o -> o.updated(this));
    }

    public void pay() {
        change(state.pay());
    }

    public void ship() {
        change(state.ship());
    }

    public void deliver() {
        change(state.deliver());
    }

    public void cancel() {
        change(state.cancel());
    }

    /** Builder: assembles and validates an order before construction. */
    public static class Builder {
        private int id;
        private String customer, payment;
        private Map<Product, Integer> items = Map.of();
        private double total;
        public Builder id(int v) {
            id = v;
            return this;
        }
        public Builder customer(String v) {
            customer = v;
            return this;
        }
        public Builder items(Map<Product, Integer> v) {
            items = Map.copyOf(v);
            return this;
        }
        public Builder total(double v) {
            total = v;
            return this;
        }
        public Builder payment(String v) {
            payment = v;
            return this;
        }
        public Order build() {
            if (id <= 0 || customer == null || customer.isBlank() || payment == null || items.isEmpty() || items.values().stream().anyMatch(n -> n <= 0) || !Double.isFinite(total) || total < 0) {
                throw new IllegalArgumentException("Invalid order");
            }
            return new Order(this);
        }
    }
}
