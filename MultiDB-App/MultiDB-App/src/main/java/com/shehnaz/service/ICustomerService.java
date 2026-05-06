package com.shehnaz.service;

import com.shehnaz.entity.cx.Customer;

import java.util.List;

public interface ICustomerService {

    public Customer addCustomer(Customer customer);
    public List<Customer> getAllCustomers();
}
