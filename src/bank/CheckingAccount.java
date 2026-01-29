package bank;

public class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    
    public CheckingAccount(String accountNumber, String accountHolderName, double overdraftLimit) {
        super(accountNumber, accountHolderName);
        this.overdraftLimit = overdraftLimit;
    }

    
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive");
        } else if (balance - amount < -overdraftLimit) {
            System.out.println("Overdraft limit exceeded");
        } else {
            balance -= amount;
            System.out.println("Overdraft used");
        }
    }

   
    @Override
    public String getAccountDetails() {
        return "Checking Account #" + getAccountNumber()
                + ", Balance: $" + balance
                + ", Limit: $" + overdraftLimit;
    }
}
