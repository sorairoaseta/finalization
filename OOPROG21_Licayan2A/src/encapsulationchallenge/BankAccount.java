package encapsulationchallenge;

class BankAccount {
    private String holderName;
    private double balance;

    BankAccount(String holderName) {
        this.holderName = holderName;
        this.balance = 0.0;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            // if amount is greater than 0, add it to the balance. 
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            // amount must be pos, less than or equal to your balance so you 
            // don't have to take out more than you have
        }
    }

    double getBalance() {
        return balance;
    }

    String getHolderName() {
        return holderName;
    }
    
}
