package bank;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
SavingsAccount mySavings = new SavingsAccount("SA-1001", 5000.0);
SavingsAccount mySaving = new SavingsAccount("SA-1001",500.0);
        
        // Use the Transaction system
        Transaction tx = new Transaction();
        tx.performTransaction(mySavings, "withdraw", 500.0);

        // Access static data from Bank class
        System.out.println("\nTotal Bank Accounts Active: " + bank.getTotalAccounts());

	}

}
