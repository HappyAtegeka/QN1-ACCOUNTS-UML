public abstract class Account implements Statement {
    private final String accountNumber;
    private double balance;

    public Account(String accountNumber, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be null or blank");
        }
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    protected void setBalance(double balance) { this.balance = balance; }

    public abstract void withdraw(double amount);
    public abstract void deposit(double amount);

    @Override
    public String generateStatement() {
        return "Account: " + accountNumber + ", Balance: " + balance;
    }
}