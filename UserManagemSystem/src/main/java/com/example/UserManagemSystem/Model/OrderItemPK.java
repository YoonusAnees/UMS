package com.example.UserManagemSystem.Model;

import jakarta.persistence.Embeddable;
import lombok.Data;
import java.io.Serializable;

@Data
@Embeddable
public class OrderItemPK implements Serializable {
    private String orderId;
    private String itemId;
}
