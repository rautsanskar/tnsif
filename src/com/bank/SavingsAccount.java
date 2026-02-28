package bank;

public class SavingsAccount extends Account{
	public SavingsAccount(String accNum, double initial) {
        super(accNum, initial);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Savings: Deposited " + amount);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Savings: Withdrew " + amount);
        } else {
            System.out.println("Savings: Insufficient funds!");
        }
    }

}
