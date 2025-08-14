package com.example.UserManagemSystem.Model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name="orders")
public class Order {
    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;

    private LocalDateTime date;
    private double totalPrice;

    @OneToMany(mappedBy="order", cascade=CascadeType.ALL)
    private List<OrderItem> items;
}
