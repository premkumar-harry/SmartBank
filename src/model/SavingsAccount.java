package model;

public class SavingsAccount extends BankAccount {
    public SavingsAccount(CustomerProfile profile, double initialDeposit){
        super(profile, initialDeposit);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance){
            System.out.println("--> Insufficient balance or invalid amount.");
            return false;
        }
        balance -= amount;
        addHistory("DEBIT: - Rs." + amount +" | Bal Rs," + balance);
        return true;
    }
    public String getAccountType(){
        return "Saving Account";
    }

}
