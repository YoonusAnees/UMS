package com.example.UserManagemSystem.Repository;

import com.example.UserManagemSystem.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {}

