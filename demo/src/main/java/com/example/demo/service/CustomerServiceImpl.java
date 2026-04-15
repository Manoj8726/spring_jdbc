package com.example.demo.service;

import java.util.List;

import com.example.demo.dao.CustomerDAO;
import com.example.demo.model.Customer;

public class CustomerServiceImpl implements CustomerService {

     private CustomerDAO dao;

    public void setDao(CustomerDAO dao) {
        this.dao = dao;
    }

    public void addCustomer(Customer c) {
        dao.addCustomer(c);
    }

    public void deposit(int id, double amount) {
        dao.deposit(id, amount);
    }

    public void withdraw(int id, double amount) {
        dao.withdraw(id, amount);
    }

    public void transfer(int fromId, int toId, double amount) {
        dao.transfer(fromId, toId, amount);
    }

    public List<Customer> getAllCustomers() {
        return dao.getAllCustomers();
    }

    public Customer getCustomerById(int id) {
        return dao.getCustomerById(id);
    }

}
