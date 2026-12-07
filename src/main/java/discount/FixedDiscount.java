package discount;

public record FixedDiscount(double amount) implements DiscountStrategy {
    public FixedDiscount {
        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Invalid discount");
        }
    }

    public double total(double subtotal) {
        return Math.max(0, subtotal - amount);
    }
}
