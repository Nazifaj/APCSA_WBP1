import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SavingsTracker extends JFrame implements ActionListener {

    private JTextField incomeField;
    private JTextField expenseField;
    private JTextField goalField;

    private JLabel balanceLabel;
    private JLabel goalLabel;

    private JButton addIncomeButton;
    private JButton addExpenseButton;
    private JButton setGoalButton;

    private JProgressBar progressBar;

    private double balance = 0;
    private double goal = 1000;

    public SavingsTracker() {
        setTitle("Personal Savings Tracker");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 2, 10, 10));

        add(new JLabel("Income Amount:"));
        incomeField = new JTextField();
        add(incomeField);

        addIncomeButton = new JButton("Add Income");
        addIncomeButton.addActionListener(this);
        add(addIncomeButton);

        add(new JLabel(""));

        add(new JLabel("Expense Amount:"));
        expenseField = new JTextField();
        add(expenseField);

        addExpenseButton = new JButton("Add Expense");
        addExpenseButton.addActionListener(this);
        add(addExpenseButton);

        add(new JLabel(""));

        add(new JLabel("Savings Goal:"));
        goalField = new JTextField();
        add(goalField);

        setGoalButton = new JButton("Set Goal");
        setGoalButton.addActionListener(this);
        add(setGoalButton);

        add(new JLabel(""));

        balanceLabel = new JLabel("Balance: $0.00");
        add(balanceLabel);

        goalLabel = new JLabel("Goal: $1000.00");
        add(goalLabel);

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        add(progressBar);

        add(new JLabel("Track your savings progress!"));

        updateProgress();

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            if (e.getSource() == addIncomeButton) {
                double income = Double.parseDouble(incomeField.getText());
                balance += income;
                incomeField.setText("");
            }

            if (e.getSource() == addExpenseButton) {
                double expense = Double.parseDouble(expenseField.getText());
                balance -= expense;
                expenseField.setText("");
            }

            if (e.getSource() == setGoalButton) {
                goal = Double.parseDouble(goalField.getText());
                goalField.setText("");
            }

            balanceLabel.setText(String.format("Balance: $%.2f", balance));
            goalLabel.setText(String.format("Goal: $%.2f", goal));

            updateProgress();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateProgress() {
        int percent = (int) ((balance / goal) * 100);

        if (percent > 100) {
            percent = 100;
        }

        if (percent < 0) {
            percent = 0;
        }

        progressBar.setValue(percent);
    }

    public static void main(String[] args) {
        new SavingsTracker();
    }
}