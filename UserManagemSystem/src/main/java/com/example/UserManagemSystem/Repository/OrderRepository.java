package com.example.UserManagemSystem.Repository;

import com.example.UserManagemSystem.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {}

