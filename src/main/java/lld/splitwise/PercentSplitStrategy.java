package lld.splitwise;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PercentSplitStrategy implements SplitStrategy {
    @Override
    public Map<String, Double> calculateShares(double totalAmount, List<String> participantIds, List<Double> percents) {
        Map<String, Double> shares = new HashMap<>();
        double sum = percents.stream().mapToDouble(Double::doubleValue).sum();
        if (Math.abs(sum - 100.0) > 0.01) {
            throw new IllegalArgumentException("Percentages must sum to 100");
        }
        for (int i = 0; i < participantIds.size(); i++) {
            shares.put(participantIds.get(i), Math.round(totalAmount * percents.get(i) / 100.0 * 100.0) / 100.0);
        }
        return shares;
    }
}
