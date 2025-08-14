package com.example.UserManagemSystem.Repository;

import com.example.UserManagemSystem.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {}
