package org.example.account;

import java.math.BigDecimal;

import org.example.exception.BankException;
import org.example.exception.ErrorCodes;
import org.example.managment.AdvancedBankLogger;
import org.example.managment.BankActions;
import org.example.users.Customer;

public class BankAccount implements BankActions {
    private static long nextAccountNumber = 12345678911121314L;
    private final long accountNumber;
    private BigDecimal balance;
    private final Customer owner;

    public BankAccount(Customer owner, BigDecimal initialBalance) throws BankException {
        this.owner = owner;
        this.balance = MoneyAmounts.nonNegative(initialBalance);
        this.accountNumber = ++nextAccountNumber;
    }

    @Override
    public void deposit(BigDecimal amount) throws BankException {
        amount = MoneyAmounts.positive(amount);
        balance = balance.add(amount);
        AdvancedBankLogger.logInfo("واریز " + amount + " انجام شد. موجودی فعلی: " + balance);
    }

    @Override
    public void withdraw(BigDecimal amount) throws BankException {
        amount = MoneyAmounts.positive(amount);
        if (amount.compareTo(balance) > 0) throw new BankException(ErrorCodes.INSUFFICIENT_FUNDS);
        balance = balance.subtract(amount);
        AdvancedBankLogger.logInfo("برداشت " + amount + " انجام شد. موجودی فعلی: " + balance);
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }
}
