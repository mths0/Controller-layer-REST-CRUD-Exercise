package com.mths0.bankmanagementsystem.Controller;

import com.mths0.bankmanagementsystem.Api.ApiResponse;
import com.mths0.bankmanagementsystem.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/bank")
public class BankController {

    ArrayList<Customer> customers = new ArrayList<>();

    @PostMapping("/create")
    public ApiResponse createCustomer(@RequestBody Customer customer) {
        customers.add(customer);
        return new ApiResponse("Customer was created successfully");
    }

    @GetMapping("/get")
    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateCustomer(@PathVariable String id, @RequestBody Customer newCustomer) {
        for (Customer customer : customers) {
            if (customer.getId().equals(id)) {
                customers.set(customers.indexOf(customer), newCustomer);
                return new ApiResponse("Customer was updated successfully.");
            }
        }
        return new ApiResponse("Customer was not found.");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteCustomer(@PathVariable String id) {
        for (Customer customer : customers) {
            if (customer.getId().equals(id)) {
                customers.remove(customer);
                return new ApiResponse("Customer was deleted successfully.");
            }
        }
        return new ApiResponse("Customer was not found.");
    }

    @PostMapping("/deposit/{id}")
    public ApiResponse deposit(@PathVariable String id, @RequestBody double amount) {
        if (amount >= 1) {
            for (Customer customer : customers) {
                if (customer.getId().equals(id)) {
                    customer.setBalance(customer.getBalance() + amount);
                    return new ApiResponse(amount + " was deposit to " + customer.getUsername() + " successfully.");
                }
            }
            return new ApiResponse("Customer was not found.");
        } else {
            return new ApiResponse("Invalid amount entered. amount must be positive number.");
        }
    }

    @PostMapping("/withdraw/{id}")
    public ApiResponse withdraw(@PathVariable String id, @RequestBody double amount) {
        if (amount >= 1) {
            for (Customer customer : customers) {
                if (customer.getId().equals(id)) {
                    if (customer.getBalance() >= amount) {


                        customer.setBalance(customer.getBalance() - amount);
                        return new ApiResponse(amount + " was deposit to " + customer.getUsername() + " successfully.");
                    } else {
                        return new ApiResponse("Customer does not have enough balance.");
                    }
                }
            }
            return new ApiResponse("Customer was not found.");
        } else {
            return new ApiResponse("Invalid amount entered. amount must be positive number.");
        }

    }

}
