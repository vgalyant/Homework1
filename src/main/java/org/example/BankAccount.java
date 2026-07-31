package org.example;

import java.math.BigDecimal;
import java.util.List;

public class BankAccount {

    private String accountNumber;
    private BigDecimal balance;
    private User owner;
    private List<Transaction> transactions;

    public BankAccount(String user, String accountNumber) {

    }

    public void deposit(BigDecimal amount) {
        BigDecimal sum = balance.add(amount);
        balance = sum;
    }

    public void withdraw(BigDecimal amount) {
        BigDecimal sub = balance.subtract(amount);
        balance = sub;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void addTransaction(Transaction transaction) {

    }

}
