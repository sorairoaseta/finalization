package exercise5_copy;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog("Enter Account Holder:");
        String balanceStr = JOptionPane.showInputDialog("Enter Balance:");
        int balance = Integer.parseInt(balanceStr); // convert balance to number
        BankAccount originalAccount = new BankAccount(name, balance);
        BankAccount copiedAccount = new BankAccount(originalAccount);
        String message = "Original Account:\n" + originalAccount.getAccountDetails() +
                         "\n\nCopied Account:\n" + copiedAccount.getAccountDetails();

        JOptionPane.showMessageDialog(null, message);
    }
}
