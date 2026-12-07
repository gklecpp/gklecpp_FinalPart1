package payment;

public class PayPalProcessor implements PaymentProcessor {
    public boolean pay(double amount) {
        return Double.isFinite(amount) && amount >= 0;
    }

    public String name() {
        return "PayPal";
    }
}
