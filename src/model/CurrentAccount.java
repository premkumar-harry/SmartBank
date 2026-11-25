package model;

public class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 10000.0;

    public CurrentAccount(CustomerProfile profile, double initialDeposit) {
        super(profile, initialDeposit);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || (balance - amount) < -OVERDRAFT_LIMIT) {
            System.out.println(">> Exceeds Current Account overdraft limit (Rs. 10,000).");
            return false;
        }
        balance -= amount;
        addHistory("DEBIT: -Rs. " + amount + " | Bal: Rs. " + balance); // DEBIT record save
        return true;
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }
}