package org.example.exception;

public class BankException extends Exception {
    private String errorCode;

    public BankException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public BankException(ErrorCodes errorCodes) {
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
