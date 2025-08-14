package com.example.UserManagemSystem.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="customers")
public class Customer {
    @Id
    private String id;
    private String name;
    private String nic;
    private String contactNo;
    private String address;
}
