package com.hdfcbank.accountservice;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public Customer save(Customer c) {
        return repo.save(c);
    }

    public Customer find(Long id) {
        return repo.findById(id).orElse(null);
    }
}
