package org.example.account;

import org.example.managment.BankActions;
import org.example.users.Customer;

public class BankAccount implements BankActions {
    private static long nextAccountNumber = 12345678911121314L;
    private final long accountNumber;
    private double balance;
    private final Customer owner;

    public BankAccount(Customer owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;
        this.accountNumber = ++nextAccountNumber;
    }

    @Override
    public void deposit(double amount) {
        if (amount>0)
        balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        if ( amount > 0 && balance >= amount)
            balance -= amount;
        else
            System.out.println("Insufficient funds");
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}
