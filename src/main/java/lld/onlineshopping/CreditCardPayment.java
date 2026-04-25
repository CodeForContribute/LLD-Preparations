package lld.onlineshopping;

public class CreditCardPayment implements PaymentStrategy {
    private final String cardNumber;

    public CreditCardPayment(String cardNumber) { this.cardNumber = cardNumber; }

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid $" + amount + " via Credit Card ending " + cardNumber.substring(cardNumber.length() - 4));
        return true;
    }

    @Override public String getMethodName() { return "Credit Card"; }
}
