package bank;

public class bank {
	// Static variable: shared across all account instances
    public static int totalAccounts = 0;

    // Static method: provides access to the global count
    public static int getTotalAccounts() {
        return totalAccounts;
    }

}
