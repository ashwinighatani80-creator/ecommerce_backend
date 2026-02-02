package com.ecommerce.flipcart.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkCartItemId;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_cart_id", nullable = false)
    private Cart cart;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_product_id", nullable = false)
    private Product product;

    private int quantity;
}
