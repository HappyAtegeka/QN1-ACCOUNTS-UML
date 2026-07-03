public class TestDriver {
    public static void main(String[] args) {
        // Create customer
        Customer customer = new Customer("Happy Ategeka Wilfred");

        // Create accounts
        SavingsAccount savings = new SavingsAccount("SA001", 1200.0);
        CurrentAccount current = new CurrentAccount("CA001", 600.0, 200.0);

        // Add accounts to customer
        customer.addAccount(savings);
        customer.addAccount(current);

        // Test operations
        savings.deposit(300);
        savings.addInterest(5);
        current.withdraw(700);

        // Display statements
        System.out.println("Customer: " + customer.getName());
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total worth: " + customer.totalWorth());
    }
}