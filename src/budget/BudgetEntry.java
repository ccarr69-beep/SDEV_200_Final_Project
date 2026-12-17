package budget;

import java.io.Serializable;

public class BudgetEntry implements Serializable {
    private String description;
    private double amount;
    private BudgetBucket bucket;

    public BudgetEntry(String description, double amount, BudgetBucket bucket) {
        this.description = description;
        this.amount = amount;
        this.bucket = bucket;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public BudgetBucket getBucket() {
        return bucket;
    }
}
