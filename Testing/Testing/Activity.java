public class Activity {
    private String transactionType;
    private double transactionAmount;
    private String transactionDate;

    public Activity(String transactionType, double transactionAmount, String transactionDate) {
        if (transactionAmount < 0) {
            throw new IllegalArgumentException("Transaction amount cannot be negative.");
        }
        if (transactionType == null || transactionType.trim().isEmpty()) {
            throw new IllegalArgumentException("Transaction type cannot be empty.");
        }
        this.transactionType = transactionType;
        this.transactionAmount = transactionAmount;
        this.transactionDate = transactionDate;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getTransactionAmount() {
        return transactionAmount;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    @Override
    public String toString() {
        return transactionType + " | £" + String.format("%.2f", transactionAmount) + " | " + transactionDate;
    }
}
