package state;

public class ShippedState implements OrderState {
    public String name() {
        return "SHIPPED";
    }

    public OrderState deliver() {
        return new DeliveredState();
    }
}
