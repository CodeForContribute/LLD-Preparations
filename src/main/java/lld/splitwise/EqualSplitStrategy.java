package lld.splitwise;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EqualSplitStrategy implements SplitStrategy {
    @Override
    public Map<String, Double> calculateShares(double totalAmount, List<String> participantIds, List<Double> params) {
        Map<String, Double> shares = new HashMap<>();
        double each = totalAmount / participantIds.size();
        for (String id : participantIds) {
            shares.put(id, Math.round(each * 100.0) / 100.0);
        }
        return shares;
    }
}
