package lld.splitwise;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExactSplitStrategy implements SplitStrategy {
    @Override
    public Map<String, Double> calculateShares(double totalAmount, List<String> participantIds, List<Double> exactAmounts) {
        Map<String, Double> shares = new HashMap<>();
        double sum = 0;
        for (int i = 0; i < participantIds.size(); i++) {
            shares.put(participantIds.get(i), exactAmounts.get(i));
            sum += exactAmounts.get(i);
        }
        if (Math.abs(sum - totalAmount) > 0.01) {
            throw new IllegalArgumentException("Exact amounts don't sum to total");
        }
        return shares;
    }
}
