package com.example.pagila_api.repository;

import com.example.pagila_api.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CustomerRepository
        extends JpaRepository<Customer,Integer>{

    //Consulta con JPA        
    List<Customer> findByLastName(String lastName);


    // ==============================
    //  CONSULTA SQL NATIVA
    // ==============================

    @Query(value ="""
            SELECT * 
            FROM customer
            WHERE active = 1
            """,nativeQuery = true)
    List<Customer> getActiveCustomers();
}
