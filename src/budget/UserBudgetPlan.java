package budget;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class UserBudgetPlan implements Serializable {
    private String username;
    private double monthlyNetIncome;
    private List<BudgetEntry> entries = new ArrayList<>();

    public UserBudgetPlan(String username, double monthlyNetIncome) {
        this.username = username;
        this.monthlyNetIncome = monthlyNetIncome;
    }

    public String getUsername() {
        return username;
    }

    public double getMonthlyNetIncome() {
        return monthlyNetIncome;
    }

    public void setMonthlyNetIncome(double monthlyNetIncome) {
        this.monthlyNetIncome = monthlyNetIncome;
    }

    public List<BudgetEntry> getEntries() {
        return entries;
    }
    public void addEntry(BudgetEntry entry) {
        entries.add(entry);
    }
    public Map<BudgetBucket, Double> getActualSpendingByBucket() {
        Map<BudgetBucket, Double> totals = new EnumMap<>(BudgetBucket.class);
        for (BudgetBucket bucket : BudgetBucket.values()) {
            totals.put(bucket, 0.0);
        }
        for (BudgetEntry entry : entries) {
            totals.put(entry.getBucket(), totals.get(entry.getBucket()) + entry.getAmount());
        }
        return totals;
    }
}
