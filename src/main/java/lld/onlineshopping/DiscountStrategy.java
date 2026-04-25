package lld.onlineshopping;

/** Pluggable discount rule applied at checkout to compute a reduction on the subtotal. */
public interface DiscountStrategy {
    /** Returns the discount amount (always ≥ 0, always ≤ subtotal). */
    double calculateDiscount(double subtotal);

    String getDescription();

    /** Fixed amount off, capped at subtotal. */
    static DiscountStrategy flat(double amount) {
        return new DiscountStrategy() {
            @Override public double calculateDiscount(double subtotal) { return Math.min(amount, subtotal); }
            @Override public String getDescription() { return "FLAT $" + amount + " off"; }
        };
    }

    /** Percentage off, capped. */
    static DiscountStrategy percent(double pct) {
        return new DiscountStrategy() {
            @Override public double calculateDiscount(double subtotal) { return subtotal * pct / 100.0; }
            @Override public String getDescription() { return pct + "% off"; }
        };
    }

    /** "$X off when subtotal exceeds $threshold". */
    static DiscountStrategy threshold(double threshold, double amount) {
        return new DiscountStrategy() {
            @Override public double calculateDiscount(double subtotal) {
                return subtotal >= threshold ? Math.min(amount, subtotal) : 0;
            }
            @Override public String getDescription() {
                return "$" + amount + " off when subtotal ≥ $" + threshold;
            }
        };
    }
}
