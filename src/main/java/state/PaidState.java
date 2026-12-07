package state;

public class PaidState implements OrderState {
    public String name() {
        return "PAID";
    }

    public OrderState ship() {
        return new ShippedState();
    }

    public OrderState cancel() {
        return new CancelledState();
    }
}
