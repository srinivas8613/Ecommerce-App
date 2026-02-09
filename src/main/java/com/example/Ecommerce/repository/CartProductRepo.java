package com.example.Ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.example.Ecommerce.models.CartProduct;

public interface CartProductRepo extends JpaRepository<CartProduct, Integer> {

    @Transactional
    void deleteByCartUserUserIdAndProductProductId(int userId, Integer productId);

}
