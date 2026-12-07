package payment;

/**
 * Factory Method: subclasses decide which payment processor to create.
 */
public abstract class PaymentFactory {
    public abstract PaymentProcessor createProcessor();
}
