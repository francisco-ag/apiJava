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

    // ---------------------------------
    // Buscar cliente por ID
    // ---------------------------------
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Integer id) {
        return service.findById(id);
    }

    // ---------------------------------
    // Buscar cliente por apellido JPA
    // ---------------------------------
    @GetMapping("/lastname/{lastName}")
    public List<Customer> getCustomersByLastName(@PathVariable String lastName) {
        return service.findByLastName(lastName);
    }

    // -------------------------------------------
    // Clentes activos usando consulta SQL nativa
    // -------------------------------------------
    @GetMapping("/active")
    public List<Customer> getActiveCustomers() {
        return service.getActiveCustomers();
    }









}
