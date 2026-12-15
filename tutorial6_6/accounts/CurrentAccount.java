package accounts;

public class CurrentAccount extends Account {

    double overdraftLimit;

    public CurrentAccount(int accountNo, String name,
                          double balance, double overdraftLimit) {

        super(accountNo, name, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void displayDetails() {

        System.out.println("\nCurrent Account");
        System.out.println("Account Number: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}