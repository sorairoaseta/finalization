package exercise5_copy;

public class BankAccount {
	    private String accountHolder;
	    private int balance;

	    public BankAccount(String accountHolder, int balance) {
	        this.accountHolder = accountHolder;
	        this.balance = balance;
	    }

	    public BankAccount(BankAccount other) {
	        this.accountHolder = other.accountHolder;
	        this.balance = other.balance;
	    }

	    public String getAccountDetails() {
	        return "Account Holder: " + accountHolder + "\nBalance: " + balance;
	    }
	}
