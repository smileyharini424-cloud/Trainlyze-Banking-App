public class Account {

    // 1. Private data members (Encapsulation)
    private String customerId;
    private String customerName;
    private double balance;
    private String previousTransaction;

    // 2. Constructor
    public Account(String customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.balance = 0.0;
        this.previousTransaction = "No transaction yet";
    }

    // 3. Getter and Setter methods
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    // 4. Deposit method
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount! Deposit must be positive.");
            return;
        }

        balance += amount;

        previousTransaction = "Deposited: Rs. " + amount;

        System.out.println("Deposit successful!");
        System.out.printf("Deposited Amount: Rs. %.2f%n", amount);
        System.out.printf("Available Balance: Rs. %.2f%n", balance);
    }

    // 5. Withdraw method
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount! Withdrawal must be positive.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= amount;

        previousTransaction = "Withdrawn: Rs. " + amount;

        System.out.println("Withdrawal successful!");
        System.out.printf("Withdrawn Amount: Rs. %.2f%n", amount);
        System.out.printf("Available Balance: Rs. %.2f%n", balance);
    }

    // 6. Get previous transaction
    public void getPreviousTransaction() {
        System.out.println("Previous Transaction: " + previousTransaction);
    }

    // 7. Display account details
    public void displayBalance() {
        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Customer Name : " + customerName);
        System.out.printf("Balance       : Rs. %.2f%n", balance);
        System.out.println("=====================================");
    }
}