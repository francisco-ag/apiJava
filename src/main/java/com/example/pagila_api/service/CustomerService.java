package com.example.pagila_api.service;

import lombok.RequiredArgsConstructor;
import com.example.pagila_api.entity.Customer;
import com.example.pagila_api.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository repository;

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public Customer findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    // Buscar por apellido
    public List<Customer> findByLastName(String lastName) {
        return repository.findByLastName(lastName);
    }

    // Buscar clientes activos usando consulta SQL nativa
    public List<Customer> getActiveCustomers() {
        return repository.getActiveCustomers();
    }

}
