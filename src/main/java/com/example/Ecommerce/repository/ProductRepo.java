package com.example.Ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerce.models.Product;

public interface ProductRepo extends JpaRepository<Product, Integer> {

    List<Product> findByProductNameContainingIgnoreCaseOrCategoryCategoryNameContainingIgnoreCase(String productName,
            String categoryName);

    List<Product> findBySellerUserId(int userId);

}
