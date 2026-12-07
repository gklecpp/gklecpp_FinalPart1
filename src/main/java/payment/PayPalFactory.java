package payment;

public class PayPalFactory extends PaymentFactory {
    public PaymentProcessor createProcessor() {
        return new PayPalProcessor();
    }
}
