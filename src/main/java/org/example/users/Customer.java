package org.example.users;

import java.math.BigDecimal;

import org.example.account.BankAccount;
import org.example.exception.BankException;

public class Customer extends User {
    private BankAccount bankAccount;

    public Customer(String name, int age, String gender, String nationalId) {
        super(name, age, gender,nationalId);
    }

    public void openAccount(BigDecimal initialBalance) throws BankException {
        this.bankAccount = new BankAccount(this,initialBalance);
        System.out.println(" open account for " +" "+ getName());
    }
    public BankAccount getBankAccount(){
        return bankAccount;
    }

    @Override
    public void printInfo() {
        System.out.println("customer: " + getName() + ", age: " + getAge() + ", gender: " + getGender() + ", balance: " + (bankAccount == null ? "no account" : bankAccount.getBalance()));
    }
}
