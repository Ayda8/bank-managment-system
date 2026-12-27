package org.example.account;

import org.example.users.Customer;
import org.example.exception.BankException;
import org.example.exception.ErrorCodes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount(new Customer("Test", 30, "Female", "0000000001", 0), 1000);
    }

    @Test void depositIncreasesBalance() throws BankException {
        account.deposit(200);
        assertEquals(1200.0, account.getBalance());
    }

    @Test void withdrawalDecreasesBalance() throws BankException {
        account.withdraw(200);
        assertEquals(800.0, account.getBalance());
    }

    @Test void insufficientFundsPreserveBalance() {
        var error = assertThrows(BankException.class, () -> account.withdraw(1001));
        assertEquals(ErrorCodes.INSUFFICIENT_FUNDS, error.getErrorCode());
        assertEquals(1000.0, account.getBalance());
    }

    @Test void invalidDepositPreservesBalance() {
        var error = assertThrows(BankException.class, () -> account.deposit(0));
        assertEquals(ErrorCodes.INVALID_AMOUNT, error.getErrorCode());
        assertEquals(1000.0, account.getBalance());
    }
}
