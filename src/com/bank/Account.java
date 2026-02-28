package bank;

public abstract class Account {
	protected double balance;
    protected String accountNumber;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        // Increment the static counter in the Bank class
        bank.totalAccounts++;
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    
    public double getBalance() {
        return balance;
    }

}
