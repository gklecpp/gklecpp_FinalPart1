package discount;

public record PercentageDiscount(double rate) implements DiscountStrategy {
    public PercentageDiscount {
        if (!Double.isFinite(rate) || rate < 0 || rate > 1) {
            throw new IllegalArgumentException("Invalid rate");
        }
    }

    public double total(double subtotal) {
        return subtotal *(1 - rate);
    }
}
