package org.example.account;

import org.example.exception.BankException;
import org.example.exception.ErrorCodes;
import org.example.exception.MessageErrors;
import org.example.managment.AdvancedBankLogger;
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
    public void deposit(double amount) throws BankException {
        if (amount <= 0) throw new BankException(ErrorCodes.INVALID_AMOUNT, MessageErrors.INVALID_AMOUNT);
        balance += amount;
        AdvancedBankLogger.logInfo("واریز " + amount + " انجام شد. موجودی فعلی: " + balance);
    }

    @Override
    public void withdraw(double amount) throws BankException {
        if (amount <= 0) throw new BankException(ErrorCodes.INVALID_AMOUNT, MessageErrors.INVALID_AMOUNT);
        if (amount > balance) throw new BankException(ErrorCodes.INSUFFICIENT_FUNDS, MessageErrors.INSUFFICIENT_FUNDS);
        balance -= amount;
        AdvancedBankLogger.logInfo("برداشت " + amount + " انجام شد. موجودی فعلی: " + balance);
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }
}
