package org.example;

import java.math.BigDecimal;

import org.example.account.BankAccount;
import org.example.managment.BankSystem;
import org.example.users.*;

import java.util.ArrayList;
import org.example.exception.BankException;
import org.example.managment.AdvancedBankLogger;

public class Main {
    public static void main(String[] args) throws BankException {

        User[] users = {
                new Customer("Ali", 22, "Male", "1234567891"),
                new Employee("Aida", 30, "Female", "2211334455", 95000, "manager"),
                new Support("Arian", 25, "Male", "3322113344","programmer")
        };

        System.out.println("\n--- Users Info ---");
        for (User user : users) {
            user.printInfo();
        }

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Aida", 22, "Female","1122334455",95000,"manager System"));
        employees.add(new Employee("Arian", 23, "Male", "0099883322",44000,"cashier"));

        System.out.println("\n--- Employees Info Before Raise ---");
        for (Employee e : employees) e.printInfo();

        employees.get(1).increaseSalary(20);

        System.out.println("\n--- Employees Info After Raise ---");
        for (Employee e : employees) e.printInfo();

        User zahra = new User("Zahra", 32, "Female", "0099999999");
        zahra.printInfo();
        zahra.setAge(1200);
        zahra.setGender("robot");
        zahra.setName("Nima");
        zahra.printInfo();

        Customer sara = new Customer("Sara", 22, "Female", "0011111111");
        sara.openAccount(new BigDecimal("12000"));
        BankAccount saraAccount = sara.getBankAccount();

        System.out.println("\n--- Account Info ---");
        System.out.println("Account Number: " + saraAccount.getAccountNumber());
        System.out.println("Owner: " + sara.getName());
        System.out.println("Balance: " + saraAccount.getBalance());

        System.out.println("\n--- Deposit Test ---");
        saraAccount.deposit(new BigDecimal("500"));

        System.out.println("\n--- Withdraw Test ---");
        saraAccount.withdraw(new BigDecimal("300"));

        System.out.println("\n--- Invalid Withdraw Test ---");
        try {
            saraAccount.withdraw(new BigDecimal("30000"));
        } catch (BankException e) {
            AdvancedBankLogger.logError(e);
        }

        BankSystem bankSystem = new BankSystem();

        Customer sepehr = new Customer("Sepehr", 25, "Male", "9922334411");
        Customer gandom = new Customer("Gandom", 20, "Female", "9922334422");

        bankSystem.addCustomer(sepehr);
        bankSystem.addCustomer(gandom);

        sepehr.openAccount(new BigDecimal("1000"));
        gandom.openAccount(new BigDecimal("500"));

        System.out.println("\n--- Transfer Test ---");
        bankSystem.transferMoney("Sepehr", "9922334411", "Gandom", "9922334422", new BigDecimal("200"));

        System.out.println("\n--- Final Balances ---");
        System.out.println("Sepehr's balance: " + sepehr.getBankAccount().getBalance());
        System.out.println("Gandom's balance: " + gandom.getBankAccount().getBalance());
    }
}
