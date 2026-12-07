package payment;

public class CashFactory extends PaymentFactory {
    public PaymentProcessor createProcessor() {
        return new CashProcessor();
    }
}
