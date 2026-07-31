package org.example;

import java.math.BigDecimal;

public class BankService {

    public void createAccount(User user, String accountNumber) {
        BankAccount bankAccount = new BankAccount(user.toString(), accountNumber);
        user.addBankAccount(bankAccount);
    }

    public void transfer(BankAccount source, BankAccount target, BigDecimal amount) {
        if (source.getBalance().compareTo(amount) >= 0) {
            target.deposit(amount);
            source.withdraw(amount);
        } else System.out.println("Недостаточный баланс");
    }

    public getTransactionHistory(BankAccount account) {
        return getTotalBalance();

    }

    public User getTotalBalance(User user) {
        return user;
    }
}
