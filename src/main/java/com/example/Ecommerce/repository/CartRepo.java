package com.example.Ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerce.models.Cart;
import com.example.Ecommerce.models.UserInfo;

public interface CartRepo extends JpaRepository<Cart, Integer> {

    Optional<Cart> findByUserUsername(String username);

}
