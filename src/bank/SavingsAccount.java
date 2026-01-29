package bank;

public class SavingsAccount extends BankAccount {

    private double interestRate;

    
    public SavingsAccount(String accountNumber, String accountHolderName, double interestRate) {
        super(accountNumber, accountHolderName);
        this.interestRate = interestRate;
    }

   
    public void applyInterest() {
        balance += balance * interestRate;
    }

    
    @Override
    public String getAccountDetails() {
        return "Savings Account #" + getAccountNumber()
                + ", Balance: $" + balance
                + ", Rate: " + (interestRate * 100) + "%";
    }
}
