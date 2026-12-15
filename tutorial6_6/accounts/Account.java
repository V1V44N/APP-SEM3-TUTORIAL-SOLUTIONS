package accounts;

public class Account {

    protected int accountNo;
    protected String name;
    protected double balance;

    public Account(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    public void displayDetails() {
        System.out.println("Account Number: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}