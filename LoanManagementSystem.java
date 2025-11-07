import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoanManagementSystem extends JFrame {
    private JTextField nameField, amountField, rateField, durationField;
    private JTextArea resultArea;
    private JButton calculateButton;

    public LoanManagementSystem() {
        setTitle("Loan Management System");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 2, 10, 10));

        // Labels and fields
        add(new JLabel("Customer Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Loan Amount:"));
        amountField = new JTextField();
        add(amountField);

        add(new JLabel("Interest Rate (%):"));
        rateField = new JTextField();
        add(rateField);

        add(new JLabel("Duration (Months):"));
        durationField = new JTextField();
        add(durationField);

        // Button
        calculateButton = new JButton("Calculate");
        add(calculateButton);

        // Result area
        add(new JLabel("Results:"));
        resultArea = new JTextArea(5, 20);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        add(scrollPane);

        // Action listener
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateLoan();
            }
        });

        setVisible(true);
    }

    private void calculateLoan() {
        try {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Customer name cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double amount = Double.parseDouble(amountField.getText());
            if (amount <= 0) {
                JOptionPane.showMessageDialog(this, "Loan amount must be positive.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double rate = Double.parseDouble(rateField.getText());
            if (rate <= 0) {
                JOptionPane.showMessageDialog(this, "Interest rate must be positive.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int duration = Integer.parseInt(durationField.getText());
            if (duration <= 0) {
                JOptionPane.showMessageDialog(this, "Duration must be positive.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Loan loan = new Loan(name, amount, rate, duration);
            double emi = LoanCalculator.calculateEMI(loan);
            double total = LoanCalculator.calculateTotalPayable(loan);

            resultArea.setText("Customer: " + name + "\n" +
                               "Loan Amount: $" + String.format("%.2f", amount) + "\n" +
                               "Interest Rate: " + rate + "%\n" +
                               "Duration: " + duration + " months\n" +
                               "EMI: $" + String.format("%.2f", emi) + "\n" +
                               "Total Payable: $" + String.format("%.2f", total));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for amount, rate, and duration.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoanManagementSystem());
    }
}
