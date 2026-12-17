package budget;

import java.util.Map;

public interface AllocationCalculator {
    Map<BudgetBucket, Double> calculateTargets(double monthlyNetIncome);
}