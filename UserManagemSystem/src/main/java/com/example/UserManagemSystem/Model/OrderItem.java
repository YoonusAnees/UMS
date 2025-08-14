package com.example.UserManagemSystem.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="order_items")
public class OrderItem {
    @EmbeddedId
    private OrderItemPK id;

    @ManyToOne
    @MapsId("orderId")
    @JoinColumn(name="order_id")
    private Order order;

    @ManyToOne
    @MapsId("itemId")
    @JoinColumn(name="item_id")
    private Item item;

    private int quantity;
}
