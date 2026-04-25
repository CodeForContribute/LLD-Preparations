package lld.onlineshopping;

public interface PaymentStrategy {
    boolean pay(double amount);
    String getMethodName();
}
