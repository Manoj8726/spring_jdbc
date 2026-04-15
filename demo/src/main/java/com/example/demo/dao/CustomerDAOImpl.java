package com.example.demo.dao;

import com.example.demo.model.Customer;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

public class CustomerDAOImpl implements CustomerDAO {


    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void addCustomer(Customer c) {
        String sql = "INSERT INTO customer VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, c.getCustomerId(), c.getCustomerName(), c.getAccountNumber(), c.getBalance());
        System.out.println("Customer Added");
    }

    public void deposit(int id, double amount) {
        String sql = "UPDATE customer SET balance = balance + ? WHERE customer_id = ?";
        jdbcTemplate.update(sql, amount, id);
        System.out.println("Amount Deposited");
    }

    public void withdraw(int id, double amount) {
        String sql = "UPDATE customer SET balance = balance - ? WHERE customer_id = ?";
        jdbcTemplate.update(sql, amount, id);
        System.out.println("Amount Withdrawn");
    }

    public void transfer(int fromId, int toId, double amount) {
        withdraw(fromId, amount);
        deposit(toId, amount);
        System.out.println("Amount Transferred");
    }

    public List<Customer> getAllCustomers() {
        String sql = "SELECT * FROM customer";
        return jdbcTemplate.query(sql, (rs, rowNum) ->
            new Customer(
                rs.getInt("customer_id"),
                rs.getString("customer_name"),
                rs.getString("account_number"),
                rs.getDouble("balance")
            )
        );
    }

    public Customer getCustomerById(int id) {
        String sql = "SELECT * FROM customer WHERE customer_id = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{id}, (rs, rowNum) ->
            new Customer(
                rs.getInt("customer_id"),
                rs.getString("customer_name"),
                rs.getString("account_number"),
                rs.getDouble("balance")
            )
        );
    }

}
