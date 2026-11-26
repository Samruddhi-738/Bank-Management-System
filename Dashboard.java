
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Dashboard extends JFrame {

    private User user;
    private BankAccount account;
    private JLabel balanceLabel;

    public Dashboard(User user) {

        this.user = user;
        this.account = user.getBankAccount();

        setTitle("Bank Management System - Dashboard");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 244, 250));

        JLabel title = new JLabel("BANKING DASHBOARD");
        title.setBounds(175, 25, 350, 35);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(25, 50, 90));
        panel.add(title);

        JLabel welcomeLabel = new JLabel(
                "Welcome, " + account.getAccountHolder());
        welcomeLabel.setBounds(40, 85, 400, 30);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 17));
        panel.add(welcomeLabel);

        JLabel accountLabel = new JLabel(
                "Account Number: " + account.getAccountNumber());
        accountLabel.setBounds(40, 125, 400, 25);
        panel.add(accountLabel);

        balanceLabel = new JLabel();
        balanceLabel.setBounds(40, 165, 450, 35);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 20));
        balanceLabel.setForeground(new Color(0, 120, 70));
        panel.add(balanceLabel);

        updateBalance();

        JButton depositButton = new JButton("DEPOSIT");
        depositButton.setBounds(60, 240, 150, 45);
        panel.add(depositButton);

        JButton withdrawButton = new JButton("WITHDRAW");
        withdrawButton.setBounds(250, 240, 150, 45);
        panel.add(withdrawButton);

        JButton historyButton = new JButton("TRANSACTION HISTORY");
        historyButton.setBounds(60, 320, 200, 45);
        panel.add(historyButton);

        JButton logoutButton = new JButton("LOGOUT");
        logoutButton.setBounds(320, 320, 150, 45);
        logoutButton.setBackground(new Color(180, 40, 40));
        logoutButton.setForeground(Color.WHITE);
        panel.add(logoutButton);

        depositButton.addActionListener(e -> depositMoney());

        withdrawButton.addActionListener(e -> withdrawMoney());

        historyButton.addActionListener(e -> showHistory());

        logoutButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        add(panel);
        setVisible(true);
    }

    private void updateBalance() {
        balanceLabel.setText(
                "Available Balance: Rs. " + account.getBalance());
    }

    private void depositMoney() {

        String input = JOptionPane.showInputDialog(
                this, "Enter deposit amount:");

        if (input == null) return;

        try {
            double amount = Double.parseDouble(input);

            if (account.deposit(amount)) {
                JOptionPane.showMessageDialog(this,
                        "Money Deposited Successfully!");
                updateBalance();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid positive amount!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid number!");
        }
    }

    private void withdrawMoney() {

        String input = JOptionPane.showInputDialog(
                this, "Enter withdrawal amount:");

        if (input == null) return;

        try {
            double amount = Double.parseDouble(input);

            if (account.withdraw(amount)) {
                JOptionPane.showMessageDialog(this,
                        "Money Withdrawn Successfully!");
                updateBalance();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid amount or insufficient balance!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid number!");
        }
    }

    private void showHistory() {

        ArrayList<String> transactions =
                account.getTransactions();

        StringBuilder history = new StringBuilder();

        for (String transaction : transactions) {
            history.append(transaction).append("\n");
        }

        JOptionPane.showMessageDialog(this,
                history.toString(),
                "Transaction History",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
