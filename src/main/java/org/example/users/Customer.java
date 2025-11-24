package org.example.users;

import org.example.account.BankAccount;

public class Customer extends User {
    private double balance;
    private BankAccount bankAccount;

    public Customer(String name, int age, String gender, String nationalId,double balance) {
        super(name, age, gender,nationalId);
        this.balance = balance;
    }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public void openAccount(double initialBalance){
        this.bankAccount = new BankAccount(this,initialBalance);
        System.out.println(" open account for " +" "+ getName());
    }
    public BankAccount getBankAccount(){
        return bankAccount;
    }

    @Override
    public void printInfo() {
        System.out.println("customer: " + getName() + ", age: " + getAge() + ", gender: " + getGender() + ", balance: " + balance);
    }
}
