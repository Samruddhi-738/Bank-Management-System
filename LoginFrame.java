
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Bank Management System - Login");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 244, 250));

        JLabel title = new JLabel("BANK MANAGEMENT SYSTEM");
        title.setBounds(55, 35, 340, 35);
        title.setFont(new Font("Arial", Font.BOLD, 19));
        title.setForeground(new Color(25, 50, 90));
        panel.add(title);

        JLabel subtitle = new JLabel("Welcome Back! Please Login");
        subtitle.setBounds(115, 80, 250, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(subtitle);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(65, 135, 100, 25);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(165, 135, 200, 30);
        panel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(65, 190, 100, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(165, 190, 200, 30);
        panel.add(passwordField);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(100, 255, 110, 35);
        loginButton.setBackground(new Color(25, 50, 90));
        loginButton.setForeground(Color.WHITE);
        panel.add(loginButton);

        JButton registerButton = new JButton("REGISTER");
        registerButton.setBounds(230, 255, 110, 35);
        panel.add(registerButton);

        loginButton.addActionListener(e -> loginUser());

        registerButton.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        add(panel);
        setVisible(true);
    }

    private void loginUser() {

        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        User user = RegisterFrame.getUser();

        if (user != null && user.login(username, password)) {
            JOptionPane.showMessageDialog(this,
                    "Login Successful!");

            new Dashboard(user);
            dispose();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password!",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
