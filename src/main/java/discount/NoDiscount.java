package discount;

public class NoDiscount implements DiscountStrategy {
    public double total(double subtotal) {
        return subtotal;
    }
}
