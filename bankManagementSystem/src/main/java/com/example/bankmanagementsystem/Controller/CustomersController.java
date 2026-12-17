package com.example.bankmanagementsystem.Controller;

import com.example.bankmanagementsystem.Model.Customers;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomersController {
    ArrayList<Customers> customers = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customers> getCustomers() {
        return customers;
    }

    @PostMapping("/add")
    public String addCustomer(@RequestBody Customers customer) {
        customers.add(customer);
        return "Customer added successfully.";
    }

    @PutMapping("/update/{index}")
    public String updateCustomer(@PathVariable int index, @RequestBody Customers customer) {
        customers.set(index, customer);
        return "Customer update successfully.";
    }

    @DeleteMapping("/delete/{index}")
    public String deleteCustomer(@PathVariable int index) {
        customers.remove(index);
        return "Customer delete successfully.";
    }

    @PutMapping("/deposit/{index}/{amount}")
    public String deposit(@PathVariable int index, @PathVariable double amount) {
        if (amount > 0) {
            customers.get(index).setBalance(customers.get(index).getBalance() + amount);
            return "deposit successfully.";
        } else {
            return "invalid amount. ";
        }
    }

    @PutMapping("/withdraw/{index}/{amount}")
    public String withdraw(@PathVariable int index, @PathVariable double amount) {
        if (amount <= customers.get(index).getBalance() && amount > 0) {
            customers.get(index).setBalance(customers.get(index).getBalance() - amount);
            return "withdraw successfully.";
        } else {
            return "Insufficient balance  or invalid amount. ";
        }
    }
}
