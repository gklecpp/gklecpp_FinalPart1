package discount;

/**
 * Strategy: interchangeable algorithms for calculating a discounted total.
 */
public interface DiscountStrategy {
    double total(double subtotal);
}
