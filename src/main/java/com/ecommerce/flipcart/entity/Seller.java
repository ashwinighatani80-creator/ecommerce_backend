package com.ecommerce.flipcart.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seller {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkSellerId;
    private String storeName;
    private Boolean verified;
    @OneToOne
    @JoinColumn(name = "fk_user_id", nullable = false, unique = true)
    private User user;
}



