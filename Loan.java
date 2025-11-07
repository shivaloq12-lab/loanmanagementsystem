public class Loan {
    private String customerName;
    private double loanAmount;
    private double interestRate; // annual rate in %
    private int durationMonths;

    public Loan(String customerName, double loanAmount, double interestRate, int durationMonths) {
        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.durationMonths = durationMonths;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }
}
