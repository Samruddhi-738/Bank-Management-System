
public class User {

    private String username;
    private String password;
    private BankAccount bankAccount;

    public User(String username, String password, BankAccount bankAccount) {
        this.username = username;
        this.password = password;
        this.bankAccount = bankAccount;
    }

    public String getUsername() {
        return username;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username)
                && this.password.equals(password);
    }
}