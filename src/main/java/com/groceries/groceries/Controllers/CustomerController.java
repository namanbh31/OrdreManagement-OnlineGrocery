package com.groceries.groceries.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.groceries.groceries.Entites.Customer;
import com.groceries.groceries.Repositories.CustomerRepository;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    CustomerRepository customerRepository;
    @GetMapping("/all")
    public List<Customer> customer() {
        return customerRepository.findAll();
    }
    @PostMapping("/add")
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerRepository.save(customer);
    }
    @PutMapping("/update")
    public Customer updateCustomer(@RequestBody Customer customer) {
        if(!customerRepository.existsById(customer.getId())){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer with id " + customer.getId() + " does not exist");
        }
        return customerRepository.save(customer);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        if(!customerRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer with id " + id + " does not exist");
        }
        customerRepository.deleteById(id);
        return "Customer with id " + id + " deleted successfully";
    }
    
}
