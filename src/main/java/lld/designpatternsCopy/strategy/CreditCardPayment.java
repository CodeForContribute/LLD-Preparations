package lld.designpatternsCopy.strategy;

/*
 * STEP 2 : Implement Concrete Strategies
 *       - Each class encapsulates one algo/approach
 *       - They are independent of each other
 *       - New strategies can be added without touching existing code.
 *
 * */
public class CreditCardPayment implements PaymentStrategy {

    private final String cardNumber;
    private final String name;

    public CreditCardPayment(String cardNumber, String name) {
        this.cardNumber = cardNumber;
        this.name = name;
    }

    @Override
    public boolean pay(double amount) {
        // In real code: call payment gateway API
        System.out.println("Paid ₹" + amount + " via Credit Card ****"
                + cardNumber.substring(cardNumber.length() - 4) + " (" + name + ")");
        return true;
    }

    @Override
    public String getMethodName() {
        return "Credit Card";
    }
}
