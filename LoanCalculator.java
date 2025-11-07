public class LoanCalculator {
    public static double calculateEMI(Loan loan) {
        double principal = loan.getLoanAmount();
        double annualRate = loan.getInterestRate() / 100.0;
        double monthlyRate = annualRate / 12.0;
        int months = loan.getDurationMonths();

        if (monthlyRate == 0) {
            return principal / months;
        }

        double emi = principal * monthlyRate * Math.pow(1 + monthlyRate, months) / (Math.pow(1 + monthlyRate, months) - 1);
        return emi;
    }

    public static double calculateTotalPayable(Loan loan) {
        double emi = calculateEMI(loan);
        return emi * loan.getDurationMonths();
    }
}
