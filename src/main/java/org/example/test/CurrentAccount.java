package org.example.test;

public class CurrentAccount implements Account{
    private String name;
    private double balance;
    private String accountNo;

    public CurrentAccount(String name, String accountNo) {
        this.name = name;
        this.accountNo = accountNo.substring(1) ;
        this.balance = 0;
    }

    @Override
    public void deposit(double amount) {
        this.balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > this.balance) {
            System.out.println("Insufficient Balance");
        } else {
            this.balance -= amount;
        }
    }

    @Override
    public double calculateInterest(double amount) {
        return 0.1 * amount;
    }

    @Override
    public double viewBalance() {
        return this.balance;
    }

    @Override
    public String toString() {
        return "CurrentAccount{" +
                "name='" + name + '\'' +
                ", balance=" + balance +
                ", accountNo='" + accountNo + '\'' +
                '}';
    }
}
