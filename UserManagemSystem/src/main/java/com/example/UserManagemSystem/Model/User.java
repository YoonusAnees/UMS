package com.example.UserManagemSystem.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="users")
public class User {
    @Id
    private String username;
    private String password;
    private String role;
}
