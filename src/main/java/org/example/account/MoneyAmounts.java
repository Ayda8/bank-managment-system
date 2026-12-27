package org.example.account;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.example.exception.BankException;
import org.example.exception.ErrorCodes;

public final class MoneyAmounts {
    private MoneyAmounts() {}

    public static BigDecimal nonNegative(BigDecimal amount) throws BankException {
        if (amount == null || amount.signum() < 0)
            throw new BankException(ErrorCodes.INVALID_AMOUNT);
        try {
            return amount.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new BankException(ErrorCodes.INVALID_AMOUNT);
        }
    }

    public static BigDecimal positive(BigDecimal amount) throws BankException {
        BigDecimal normalized = nonNegative(amount);
        if (normalized.signum() == 0)
            throw new BankException(ErrorCodes.INVALID_AMOUNT);
        return normalized;
    }
}
