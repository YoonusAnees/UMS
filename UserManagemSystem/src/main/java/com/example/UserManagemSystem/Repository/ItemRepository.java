package com.example.UserManagemSystem.Repository;

import com.example.UserManagemSystem.Model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, String> {}
