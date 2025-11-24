package org.example.managment;

import org.example.exception.BankException;

public class AdvancedBankLogger {
    public static void logInfo(String message) {
        System.out.println("info: " + message);
    }

    public static void logError(BankException e) {
        System.out.println("error [" + e.getErrorCode() + "]: " + e.getMessage());

    }
}
