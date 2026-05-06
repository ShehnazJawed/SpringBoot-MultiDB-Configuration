package com.shehnaz.controller;
import com.shehnaz.entity.cx.Customer;
import com.shehnaz.service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class CustomerController {

    @Autowired
    private ICustomerService iCustomerService;

    @PostMapping("/addCustomer")
    public ResponseEntity<Customer> addCustomer(@RequestBody Customer customer){
        Customer response = iCustomerService.addCustomer(customer);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/getAllCustomers")
    public ResponseEntity<List<Customer>> getAllCustomers(){
        List<Customer> response = iCustomerService.getAllCustomers();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
