package payment;

import model.BankAccount;

public interface PaymentGateway {
    boolean pay(BankAccount account, String targetId, double amount);
}