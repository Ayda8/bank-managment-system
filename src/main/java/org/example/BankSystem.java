package org.example;

import java.util.ArrayList;

public class BankSystem {
    private ArrayList<Customer> customers;

    public BankSystem() {
        customers = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer added: " + customer.getName());
    }

    public Customer findCustomer(String name, String nationalId) {
        for (Customer customer : customers) {
            if (customer.getName().equalsIgnoreCase(name)
                    && customer.getNationalId().equals(nationalId)) {
                return customer;
            }
        }
        return null;
    }

    public void removeCustomer(String name, String nationalId) {
        Customer toRemove = findCustomer(name, nationalId);
        if (toRemove != null) {
            customers.remove(toRemove);
            System.out.println("Customer (" + name + " - " + nationalId + ") removed successfully.");
        } else {
            System.out.println("Customer not found or wrong information!");
        }
    }
    public void transferMoney(String senderName, String senderNationalId
    ,String receiverName, String receiverNationalId, double amount){
        Customer sender = findCustomer(senderName,senderNationalId);
        Customer receiver = findCustomer(receiverName,receiverNationalId);
        if (sender == null || receiver == null) {
            System.out.println("❌ Sender or receiver not found!");
            return;
        }
        BankAccount senderAccount = sender.getBankAccount();
        BankAccount receiverAccount = receiver.getBankAccount();

        if (senderAccount == null || receiverAccount == null) {
            System.out.println("❌ One of the customers doesn't have a bank account!");
            return;
        }
        if (senderAccount.getBalance()>= amount){
            senderAccount.withdraw(amount);
            receiverAccount.deposit(amount);
            System.out.println("✅ Transferred " + amount + " from " + sender.getName() +
                    " to " + receiver.getName());
        } else {
            System.out.println("❌ Insufficient funds in sender's account!");
        }
    }
    public void showAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found in the bank.");
            return;
        }

        System.out.println("\n--- All Customers ---");
        for (Customer customer : customers) {
            customer.printInfo();
            if (customer.getBankAccount() != null) {
                System.out.println("Account Balance: " + customer.getBankAccount().getBalance());
            } else {
                System.out.println("No bank account opened yet.");
            }
            System.out.println("-----------------------");
        }
    }

}
