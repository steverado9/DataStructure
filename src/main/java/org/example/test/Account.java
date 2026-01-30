package org.example.test;
// Accounts should be an interface with methods to deposit, withdraw, calculate interest, and view balances.

public interface Account {

    void deposit(double amount);

    void withdraw(double amount);

    double calculateInterest(double amount);

    double viewBalance();
}
