package com.example.UserManagemSystem.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="items")
public class Item {
    @Id
    private String id;
    private String code;
    private String name;
    private double price;
    private int quantity;
}
