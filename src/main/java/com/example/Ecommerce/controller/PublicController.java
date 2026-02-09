package com.example.Ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ecommerce.models.Product;
import com.example.Ecommerce.repository.ProductRepo;
import com.example.Ecommerce.repository.UserInfoRepository;

@RestController
@RequestMapping("/api/public")
public class PublicController {

    @Autowired
    ProductRepo productRepo;

    @Autowired
    UserInfoRepository userRepo;

    @Autowired
    private AuthenticationManager authenticationManager;

    @GetMapping("/product/search")
    public List<Product> getAllProducts(@RequestParam String keyword) {
        return productRepo.findByProductNameContainingIgnoreCaseOrCategoryCategoryNameContainingIgnoreCase(keyword,
                keyword);
    }

    @GetMapping("product")
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

}
