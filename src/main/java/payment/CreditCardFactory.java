package payment;

public class CreditCardFactory extends PaymentFactory {
    public PaymentProcessor createProcessor() {
        return new CreditCardProcessor();
    }
}
