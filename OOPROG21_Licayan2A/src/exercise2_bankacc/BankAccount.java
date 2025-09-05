package exercise2_bankacc;

public class BankAccount {
	
	String account;
	float balance;
	
	BankAccount() {
		account = "000000";
		balance = 0;
	}
	
	BankAccount(String account, float balance) {
		this.account = account;
		this.balance = balance;
	}
	
	void displayAccount() {
		System.out.println("Account: " + account + ", " + "Balance: P" + balance);
		
	}
}