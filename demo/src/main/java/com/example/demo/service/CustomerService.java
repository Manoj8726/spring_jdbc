package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Customer;

public interface CustomerService {

     void addCustomer(Customer c);
    void deposit(int id, double amount);
    void withdraw(int id, double amount);
    void transfer(int fromId, int toId, double amount);
    List<Customer> getAllCustomers();
    Customer getCustomerById(int id);
}
