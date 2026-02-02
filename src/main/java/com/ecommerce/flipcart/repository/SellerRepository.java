package com.ecommerce.flipcart.repository;

import com.ecommerce.flipcart.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {

    boolean existsByUserPkUserId(Long userId);
}
