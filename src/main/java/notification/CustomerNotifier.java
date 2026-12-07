package notification;

import model.Order;

public class CustomerNotifier implements OrderObserver {
    public void updated(Order order) {
        System.out.println("Notification for " + order.customer() + ": order " + order.id() + " is " + order.status());
    }
}
