package org.example.managment;

import java.math.BigDecimal;

import org.example.exception.BankException;

public interface BankActions {
    void deposit(BigDecimal amount) throws BankException;
    void withdraw(BigDecimal amount) throws BankException;
}
