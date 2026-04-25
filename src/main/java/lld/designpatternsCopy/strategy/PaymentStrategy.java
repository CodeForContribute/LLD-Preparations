package lld.designpatternsCopy.strategy;

/*
 *  * ==========================================
 *   STRATEGY PATTERN - Complete Example
 * ==========================================
 *
 * Problem : An e-commerce system needs to support multiple payment methods.
 *          Adding a new payment method should not require changing existing code.
 *
 *  * WITHOUT STRATEGY (BAD):
 *   if (type == "CREDIT_CARD") { ... }
 *   else if (type == "UPI") { ... }
 *   else if (type == "WALLET") { ... }    <-- grows forever, violates Open/Closed
 *
 *  * WITH STRATEGY (GOOD):
 *   paymentStrategy.pay(amount);          <-- polymorphism handles dispatch
 *
 * STEP 1 : Define the strategy Interface
 *          - One method that all strategies must implement
 *          - Keep it focused : one responsibility
 *
 * */
public interface PaymentStrategy {
    boolean pay(double amount);

    String getMethodName();
}
