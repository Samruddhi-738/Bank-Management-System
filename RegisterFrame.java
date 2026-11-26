
import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {

    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField accountField;
    private JTextField balanceField;

    private static User user;

    public RegisterFrame() {

        setTitle("Bank Management System - Registration");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 244, 250));

        JLabel title = new JLabel("CREATE BANK ACCOUNT");
        title.setBounds(95, 25, 300, 30);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(25, 50, 90));
        panel.add(title);

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(50, 90, 120, 25);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(180, 90, 200, 30);
        panel.add(nameField);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 145, 120, 25);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(180, 145, 200, 30);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 200, 120, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(180, 200, 200, 30);
        panel.add(passwordField);

        JLabel accountLabel = new JLabel("Account No:");
        accountLabel.setBounds(50, 255, 120, 25);
        panel.add(accountLabel);

        accountField = new JTextField();
        accountField.setBounds(180, 255, 200, 30);
        panel.add(accountField);

        JLabel balanceLabel = new JLabel("Initial Balance:");
        balanceLabel.setBounds(50, 310, 120, 25);
        panel.add(balanceLabel);

        balanceField = new JTextField();
        balanceField.setBounds(180, 310, 200, 30);
        panel.add(balanceField);

        JButton registerButton = new JButton("CREATE ACCOUNT");
        registerButton.setBounds(130, 375, 180, 35);
        registerButton.setBackground(new Color(25, 50, 90));
        registerButton.setForeground(Color.WHITE);
        panel.add(registerButton);

        registerButton.addActionListener(e -> registerUser());

        add(panel);
        setVisible(true);
    }

    private void registerUser() {

        try {
            String name = nameField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            String accountNo = accountField.getText().trim();
            double balance = Double.parseDouble(balanceField.getText());

            if (name.isEmpty() || username.isEmpty()
                    || password.isEmpty() || accountNo.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all fields!");
                return;
            }

            if (balance < 0) {
                JOptionPane.showMessageDialog(this,
                        "Balance cannot be negative!");
                return;
            }

            BankAccount account =
                    new BankAccount(accountNo, name, balance);

            user = new User(username, password, account);

            JOptionPane.showMessageDialog(this,
                    "Account Created Successfully!");

            new LoginFrame();
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid initial balance!");
        }
    }

    public static User getUser() {
        return user;
    }
}
