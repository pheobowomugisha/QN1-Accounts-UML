import java.util.ArrayList;
import java.util.List;

public class Customer {

    private String name;
    private List<Account> accounts;

    // Constructor
    public Customer(String name) {
        this.name = name;
        accounts = new ArrayList<>();
    }

    // Add an account
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // Calculate total worth
    public double totalWorth() {

        double total = 0;

        for (Account account : accounts) {
            total += account.getBalance();
        }

        return total;
    }
}