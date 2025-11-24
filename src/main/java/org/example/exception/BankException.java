package org.example.exception;

public class BankException extends Exception {
    private final ErrorCodes errorCode;

    public BankException(ErrorCodes errorCode) {
        super(MessageErrors.getMessage(errorCode));
        this.errorCode = errorCode;
    }

    public ErrorCodes getErrorCode() {
        return errorCode;
    }
}

