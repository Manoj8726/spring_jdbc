package com.example.demo;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.demo.model.Customer;
import com.example.demo.service.CustomerService;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		   ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        CustomerService service = (CustomerService) context.getBean("customerService");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add 2.Deposit 3.Withdraw 4.Transfer 5.ShowAll 6.Enquire 7.Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Enter id, name, accNo, balance:");
                Customer c = new Customer(sc.nextInt(), sc.next(), sc.next(), sc.nextDouble());
                service.addCustomer(c);
            }

            else if (choice == 2) {
                System.out.println("Enter id and amount:");
                service.deposit(sc.nextInt(), sc.nextDouble());
            }

            else if (choice == 3) {
                System.out.println("Enter id and amount:");
                service.withdraw(sc.nextInt(), sc.nextDouble());
            }

            else if (choice == 4) {
                System.out.println("Enter fromId, toId, amount:");
                service.transfer(sc.nextInt(), sc.nextInt(), sc.nextDouble());
            }

            else if (choice == 5) {
                service.getAllCustomers().forEach(System.out::println);
            }

            else if (choice == 6) {
                System.out.println("Enter id:");
                System.out.println(service.getCustomerById(sc.nextInt()));
            }

            else {
                break;
            }
        }
    }
	}


