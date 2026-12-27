package org.example.account;
import java.math.BigDecimal;
import org.example.users.Customer;
import org.example.exception.BankException;
import org.example.exception.ErrorCodes;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BankAccount account(String amount) throws BankException {
        return new BankAccount(new Customer("Test",30,"Female","0000000001"), new BigDecimal(amount));
    }
    @Test void exactDecimalAddition() throws BankException {
        var a = account("0.10");
        a.deposit(new BigDecimal("0.20"));
        assertEquals(new BigDecimal("0.30"), a.getBalance());
    }
    @Test void withdrawal() throws BankException {
        var a = account("1000");
        a.withdraw(new BigDecimal("200"));
        assertEquals(new BigDecimal("800.00"), a.getBalance());
    }
    @Test void insufficientFunds() throws BankException {
        var a = account("1000");
        assertEquals(ErrorCodes.INSUFFICIENT_FUNDS, assertThrows(BankException.class, () -> a.withdraw(new BigDecimal("1001"))).getErrorCode());
        assertEquals(new BigDecimal("1000.00"), a.getBalance());
    }
    @Test void invalidAmounts() throws BankException {
        var a = account("1000");
        for (BigDecimal amount : new BigDecimal[]{null, BigDecimal.ZERO, new BigDecimal("-1"), new BigDecimal("0.001")}) {
            assertEquals(ErrorCodes.INVALID_AMOUNT, assertThrows(BankException.class, () -> a.deposit(amount)).getErrorCode());
            assertEquals(ErrorCodes.INVALID_AMOUNT, assertThrows(BankException.class, () -> a.withdraw(amount)).getErrorCode());
        }
        assertEquals(new BigDecimal("1000.00"), a.getBalance());
    }
    @Test void initialBalanceValidation() throws BankException {
        assertThrows(BankException.class, () -> account("-1"));
        assertThrows(BankException.class, () -> account("0.001"));
        assertEquals(new BigDecimal("0.00"), account("0").getBalance());
    }
}
