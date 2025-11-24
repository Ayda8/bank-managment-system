package org.example.managment;

import org.example.exception.BankException;

public interface BankActions {
    void deposit(double amount) throws BankException;
    void withdraw(double amount) throws BankException;
}
