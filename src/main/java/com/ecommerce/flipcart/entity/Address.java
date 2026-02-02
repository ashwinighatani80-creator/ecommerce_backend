package com.ecommerce.flipcart.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Address {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkAddressId;

    // Person / Entity
    private String fullName;          // Ashwini Ghatani
    private String phoneNumber;       // 10 digit mobile
    private String alternatePhone;    // optional

    // Address lines
    private String addressLine1;      // Flat / House No / Building

    // Location
    private String city;
    private String state;
    private String country;
    private String postalCode;        // PIN / ZIP code

    // Address type
    private String addressType;       // HOME / OFFICE / WORK / OTHER
    private Boolean isDefault;        // default shipping address

    // 🔗 Many Addresses → One User
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_user_id", nullable = false)
    private User user;
    // Metadata
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
