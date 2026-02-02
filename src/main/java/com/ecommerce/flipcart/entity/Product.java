package com.ecommerce.flipcart.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.action.internal.OrphanRemovalAction;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkProductId;
    private String name;
    private String description;
    private double price;
    private int stock;
    @OneToMany(mappedBy = "product",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<ProductImage> images =new ArrayList<>();
    @ManyToOne
    @JoinColumn(name = "fk_category_id", nullable = false)
    private Category category;
    @ManyToOne
    @JoinColumn(name = "fk_seller_id", nullable = false)
    private Seller seller;

}
