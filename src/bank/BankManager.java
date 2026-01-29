package bank;

import java.util.ArrayList;
import java.util.List;

public class BankManager {

    public static void main(String[] args) {

        
        List<BankAccount> accounts = new ArrayList<>();

       
        SavingsAccount savings = new SavingsAccount("12345", "Shalini", 0.02);
        CheckingAccount checking = new CheckingAccount("67890", "Shalini", 500);

        accounts.add(savings);
        accounts.add(checking);

       
        savings.deposit(200);
        checking.withdraw(100);
        savings.applyInterest();

        for (BankAccount account : accounts) {
            System.out.println(account.getAccountDetails());
        }
    }
}
