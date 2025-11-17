package org.example.managment;

import org.example.users.Customer;

public interface AccountManager {
    void addCustomer(Customer customer);
    void removeCustomer(String name,String nationallId);
    void transferMoney(String senderName, String senderNationalId
            ,String receiverName, String receiverNationalId, double amount);
    public Customer findCustomer(String name, String nationalId);
}
