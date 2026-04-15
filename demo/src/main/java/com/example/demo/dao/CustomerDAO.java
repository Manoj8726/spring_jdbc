package com.example.demo.dao;

import java.util.List;

import com.example.demo.model.Customer;

public interface CustomerDAO {

    void addCustomer(Customer customer);
    void deposit(int id, double amount);
    void withdraw(int id, double amount);
    void transfer(int fromId, int toId, double amount);
    List<Customer> getAllCustomers();
    Customer getCustomerById(int id);

}
