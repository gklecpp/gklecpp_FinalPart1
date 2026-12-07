package payment;

public interface PaymentProcessor {
    boolean pay(double amount);
    String name();
}
