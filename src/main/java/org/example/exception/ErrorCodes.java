package org.example.exception;

public enum ErrorCodes {
    CUSTOMER_NOT_FOUND("E001", MessageErrors.CUSTOMER_NOT_FOUNDED, ErrorLevel.CRITICAL),
    INSUFFICIENT_FUNDS("E002", MessageErrors.INSUFFICIENT_FUNDS, ErrorLevel.CRITICAL),
    ACCOUNT_NOT_FOUND("E003", MessageErrors.ACCOUNT_NOT_FOUND, ErrorLevel.WARNING),
    INVALID_AMOUNT("E004", MessageErrors.INVALID_AMOUNT, ErrorLevel.WARNING),
    SAME_ACCOUNT_TRANSFER("E005", MessageErrors.SAME_ACCOUNT_TRANSFER, ErrorLevel.INFO);

    private final String code;
    private final String message;
    private final ErrorLevel level;

    ErrorCodes(String code, String message, ErrorLevel level) {
        this.code = code;
        this.message = message;
        this.level = level;
    }

    public String getCode() { return code; }
    public String getMessage() { return message; }
    public ErrorLevel getLevel() { return level; }

    @Override
    public String toString() {
        return "[" + level + "] " + code + ": " + message;
    }
}
