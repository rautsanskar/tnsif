package bank;

public class Transaction {
	// Final variable: constant fee
    public final double transactionFee = 10;

    // Final method: logic cannot be changed by subclasses
    public final void performTransaction(Account account, String type, double amount) {
        System.out.println("\n--- Initiating " + type + " ---");
        
        if (type.equalsIgnoreCase("deposit")) {
            account.deposit(amount);
        } else if (type.equalsIgnoreCase("withdraw")) {
            // Apply the fixed final fee
            account.withdraw(amount + transactionFee);
            System.out.println("Processing fee of " + transactionFee + " applied.");
        }
        
        System.out.println("Current Balance: " + account.getBalance());
    }

}
