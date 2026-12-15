package accounts;

public class SavingsAccount extends Account {

    double interestRate;

    public SavingsAccount(int accountNo, String name,
                          double balance, double interestRate) {

        super(accountNo, name, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void displayDetails() {

        System.out.println("\nSavings Account");
        System.out.println("Account Number: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}