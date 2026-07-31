package org.example;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String name;
    public List<BankAccount> listAccounts = new ArrayList<>();

    public User(String name, String id) {
        this.name = name;
        this.id = id;
    }
    public void addBankAccount(BankAccount bankAccount) {
        listAccounts.add(bankAccount);
    }
    public List<BankAccount> getAccounts() {
        return listAccounts;
    }

}