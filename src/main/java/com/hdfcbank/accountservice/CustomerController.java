package com.hdfcbank.accountservice;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    public Customer save(@RequestBody Customer c) {
        return service.save(c); // PAN & Aadhaar auto-encrypted
    }

    @GetMapping("/{id}")
    public Customer get(@PathVariable Long id) {
        return service.find(id); // PAN & Aadhaar auto-decrypted
    }
}

