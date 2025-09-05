package encapsulationchallenge;

import javax.swing.JOptionPane;

public class Main {
	    public static void main(String[] args) {
	        String name = JOptionPane.showInputDialog("Enter Account Holder Name:");
	        BankAccount account = new BankAccount(name);

	        String depositInput = JOptionPane.showInputDialog("Enter Deposit Amount:");
	        double depositAmount = Double.parseDouble(depositInput);
	        account.deposit(depositAmount);

	        String withdrawalInput = JOptionPane.showInputDialog("Enter Withdrawal Amount:");
	        double withdrawalAmount = Double.parseDouble(withdrawalInput);
	        account.withdraw(withdrawalAmount);

	        String message = "Account Holder: " + account.getHolderName() +
	                         "\nFinal Balance: " + String.format("%.2f", account.getBalance());
	        JOptionPane.showMessageDialog(null, message);
	    }
}