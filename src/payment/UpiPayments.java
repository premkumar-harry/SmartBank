package payment;

import model.BankAccount;

public class UpiPayments implements PaymentGateway {
    @Override
    public boolean pay(BankAccount account, String upiId, double amount) {
        if (upiId == null || !upiId.contains("@") || upiId.contains(" ")) {
            System.out.println(">> Invalid UPI ID. Example: name@oksbi");
            return false;
        }
        if (account.withdraw(amount)) {
            System.out.println("\n+--------------------------------------+");
            System.out.println("|       UPI PAYMENT SUCCESSFUL         |");
            System.out.println("+--------------------------------------+");
            System.out.println("  Paid To       : " + upiId);
            System.out.println("  Amount Paid   : Rs. " + amount);
            System.out.println("  Remaining Bal : Rs. " + account.getBalance());
            System.out.println("+--------------------------------------+");
            return true;
        }
        return false;
    }
}