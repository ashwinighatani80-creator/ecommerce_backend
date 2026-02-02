package com.ecommerce.flipcart.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Deliver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @OneToOne
//    private Order order;
//    @ManyToOne
//    private User deliveryUser;
    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

}
