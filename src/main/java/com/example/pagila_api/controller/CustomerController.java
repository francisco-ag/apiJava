package com.example.pagila_api.controller;

import lombok.RequiredArgsConstructor;
import com.example.pagila_api.entity.Customer;
import com.example.pagila_api.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @GetMapping
    public List<Customer> getAll() {
        return service.findAll();
    }

}
