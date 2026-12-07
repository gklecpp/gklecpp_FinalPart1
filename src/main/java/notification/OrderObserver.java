package notification;

import model.Order;

/**
 * Observer: receives notifications when an order changes state.
 */
public interface OrderObserver {
    void updated(Order order);
}
