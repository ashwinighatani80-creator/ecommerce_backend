package com.ecommerce.flipcart.repository;

import com.ecommerce.flipcart.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    boolean existsByEmail(String email);



    User findByEmailAndPassword(String email, String password);
}
