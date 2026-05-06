package com.shehnaz.service;

import com.shehnaz.entity.cx.Customer;
import com.shehnaz.repository.cx.ICustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService implements ICustomerService{

    @Autowired
    private ICustomerRepository iCustomerRepository;

    @Override
    public Customer addCustomer(Customer customer) {
        return iCustomerRepository.save(customer);

    }

    @Override
    public List<Customer> getAllCustomers() {
        return iCustomerRepository.findAll();
    }
}
