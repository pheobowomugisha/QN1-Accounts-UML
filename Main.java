public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("John Doe");

        SavingsAccount savings = new SavingsAccount("SAV001", 1000, 0.05);
        CurrentAccount current = new CurrentAccount("CUR001", 500, 300);

        customer.addAccount(savings);
        customer.addAccount(current);

        savings.deposit(500);
        savings.withdraw(200);
        savings.addInterest();

        current.withdraw(700);

        System.out.println("Savings Account");
        System.out.println(savings.generateStatement());

        System.out.println();

        System.out.println("Current Account");
        System.out.println(current.generateStatement());

        System.out.println();

        System.out.println("Customer Total Worth: " + customer.totalWorth());
    }
}