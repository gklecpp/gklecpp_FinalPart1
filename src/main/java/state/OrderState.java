package state;

/**
 * State: each concrete state defines the permitted order transitions.
 */
public interface OrderState {
    String name();
    default OrderState pay() {
        throw new IllegalStateException("Cannot pay in " + name());
    }

    default OrderState ship() {
        throw new IllegalStateException("Cannot ship in " + name());
    }

    default OrderState deliver() {
        throw new IllegalStateException("Cannot deliver in " + name());
    }

    default OrderState cancel() {
        throw new IllegalStateException("Cannot cancel in " + name());
    }
}
