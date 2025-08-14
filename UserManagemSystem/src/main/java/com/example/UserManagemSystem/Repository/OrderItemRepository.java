package com.example.UserManagemSystem.Repository;

import com.example.UserManagemSystem.Model.OrderItem;
import com.example.UserManagemSystem.Model.OrderItemPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {}

