package com.example.Ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Ecommerce.models.CartProduct;
import com.example.Ecommerce.models.Category;
import com.example.Ecommerce.models.UserInfo;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

    Optional<Category> findByCategoryName(String categoryName);

}
