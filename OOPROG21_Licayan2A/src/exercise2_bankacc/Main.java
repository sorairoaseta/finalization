package exercise2_bankacc;

public class Main {
	
	public static void main(String[] args) {
		
		BankAccount defaultAcc = new BankAccount();
		defaultAcc.displayAccount();
	
		BankAccount customAcc = new BankAccount("123456", 5000);
		customAcc.displayAccount();
		
	}
}