public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount < 0) {
            System.out.println("Insufficient funds!");
        } else {
            setBalance(getBalance() - amount);
        }
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
    }

    public void addInterest(double rate) {
        double interest = getBalance() * (rate / 100.0);
        setBalance(getBalance() + interest);
    }
}