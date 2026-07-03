public abstract class Account implements Statement {

    protected String accountNo;
    protected double balance;

    // Constructor
    public Account(String accountNo, double opening) {
        this.accountNo = accountNo;
        this.balance = opening;
    }

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
    }

    // Abstract withdraw method
    public abstract boolean withdraw(double amount);

    // Get balance
    public double getBalance() {
        return balance;
    }

    // Implement interface method
    @Override
    public String generateStatement() {
        return "Account Number: " + accountNo +
               "\nCurrent Balance: " + balance;
    }
}