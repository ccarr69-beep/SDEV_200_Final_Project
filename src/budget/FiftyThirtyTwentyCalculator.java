package budget;

import java.util.EnumMap;
import java.util.Map;

public class FiftyThirtyTwentyCalculator implements AllocationCalculator {
    @Override
    public Map<BudgetBucket, Double> calculateTargets(double monthlyNetIncome) {
        Map<BudgetBucket, Double> targets = new EnumMap<>(BudgetBucket.class);
        for (BudgetBucket bucket : BudgetBucket.values()) {
            targets.put(bucket, monthlyNetIncome * bucket.getRatio());
        }
        return targets;
    }
}
