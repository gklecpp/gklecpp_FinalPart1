package state;

public class PendingState implements OrderState {
    public String name() {
        return "PENDING";
    }

    public OrderState pay() {
        return new PaidState();
    }

    public OrderState cancel() {
        return new CancelledState();
    }
}
