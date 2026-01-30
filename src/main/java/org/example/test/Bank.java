package org.example.test;

import java.util.ArrayList;
import java.util.List;

//Write a Java programming to create a banking system with three classes -
// Bank, Account, SavingsAccount, and CurrentAccount.
// The bank should have a list of accounts and methods for adding them.
// Accounts should be an interface with methods to deposit, withdraw, calculate interest, and view balances.
// SavingsAccount and CurrentAccount should implement the Account interface and have their own unique methods.
public class Bank {
    private List<Account> accounts;

    public Bank() {
        this.accounts = new ArrayList<>();
    }

    public void deposit(Account account, double amount) {
        account.deposit(amount);
    }

    public void withdraw(Account account, double amount) {
        account.withdraw(amount);
    }

    public double viewBalance(Account account) {
        return account.viewBalance();
    }

    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    public void printAccounts() {
        for (Account account : this.accounts) {
            System.out.println(account);
        }
    }

}
