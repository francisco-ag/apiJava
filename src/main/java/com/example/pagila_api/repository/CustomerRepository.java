package com.example.pagila_api.repository;

import com.example.pagila_api.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerRepository
        extends JpaRepository<Customer,Integer>{
    List<Customer> findByLastName(String lastName);
}
