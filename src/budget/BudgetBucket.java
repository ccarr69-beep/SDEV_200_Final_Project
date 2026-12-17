package budget;

public enum BudgetBucket {
    NEEDS(0.50, "Needs (50%)"),
    WANTS(0.30, "Wants (30%)"),
    SAVINGS(0.20, "Savings & Dept (20%)");

    private final double ratio;
    private final String label;

    BudgetBucket(double ratio, String label) {
        this.ratio = ratio;
        this.label = label;
    }

    public double getRatio() {
        return ratio;
    }

    public String getLabel() {
        return label;
    }
}
