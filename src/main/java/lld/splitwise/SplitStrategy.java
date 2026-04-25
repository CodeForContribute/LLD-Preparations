package lld.splitwise;

import java.util.List;
import java.util.Map;

public interface SplitStrategy {
    Map<String, Double> calculateShares(double totalAmount, List<String> participantIds, List<Double> params);
}
