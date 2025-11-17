package org.example.managment;

import org.example.exception.BankException;
import org.example.exception.ErrorCodes;
import org.example.account.BankAccount;
import org.example.users.Customer;

import java.util.ArrayList;

public class BankSystem implements AccountManager {
    private ArrayList<Customer> customers;

    public BankSystem() {
        customers = new ArrayList<>();
    }

    @Override
    public void addCustomer(Customer customer) {
        customers.add(customer);
        AdvancedBankLogger.logInfo("مشتری با نام " + customer.getName() + " با موفقیت اضافه شد.");
    }

    @Override
    public Customer findCustomer(String name, String nationalId) {
        for (Customer customer : customers) {
            if (customer.getName().equalsIgnoreCase(name)
                    && customer.getNationalId().equals(nationalId)) {
                return customer;
            }
        }
        return null;
    }

    @Override
    public void removeCustomer(String name, String nationalId) {
        try {
            Customer toRemove = findCustomer(name, nationalId);
            if (toRemove == null) {
                throw new BankException(ErrorCodes.CUSTOMER_NOT_FOUND);
            }

            customers.remove(toRemove);
            AdvancedBankLogger.logInfo("مشتری با نام (" + name + ") و کدملی (" + nationalId + ") با موفقیت حذف شد.");

        } catch (BankException e) {
            AdvancedBankLogger.logError(e);
        }
    }

    @Override
    public void transferMoney(String senderName, String senderNationalId,
                              String receiverName, String receiverNationalId, double amount) {
        try {
            Customer sender = findCustomer(senderName, senderNationalId);
            Customer receiver = findCustomer(receiverName, receiverNationalId);

            if (sender == null || receiver == null) {
                throw new BankException(ErrorCodes.CUSTOMER_NOT_FOUND);
            }

            if (sender.equals(receiver)) {
                throw new BankException(ErrorCodes.SAME_ACCOUNT_TRANSFER);
            }

            BankAccount senderAccount = sender.getBankAccount();
            BankAccount receiverAccount = receiver.getBankAccount();

            if (senderAccount == null || receiverAccount == null) {
                throw new BankException(ErrorCodes.ACCOUNT_NOT_FOUND);
            }

            if (amount <= 0) {
                throw new BankException(ErrorCodes.INVALID_AMOUNT);
            }

            if (senderAccount.getBalance() < amount) {
                throw new BankException(ErrorCodes.INSUFFICIENT_FUNDS);
            }

            senderAccount.withdraw(amount);
            receiverAccount.deposit(amount);
            AdvancedBankLogger.logInfo("✅ انتقال مبلغ " + amount + " از " + sender.getName() + " به " + receiver.getName() + " با موفقیت انجام شد.");

        } catch (BankException e) {
            AdvancedBankLogger.logError(e);
        }
    }

    public void showAllCustomers() {
        if (customers.isEmpty()) {
            AdvancedBankLogger.logInfo("هیچ مشتری در سیستم بانکی وجود ندارد.");
            return;
        }

        System.out.println("\n--- لیست مشتریان ---");
        for (Customer customer : customers) {
            customer.printInfo();
            if (customer.getBankAccount() != null) {
                System.out.println("موجودی حساب: " + customer.getBankAccount().getBalance());
            } else {
                System.out.println("هنوز حساب بانکی باز نکرده است.");
            }
            System.out.println("-----------------------");
        }
    }
}
