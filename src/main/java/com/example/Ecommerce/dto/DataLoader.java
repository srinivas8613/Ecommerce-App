package com.example.Ecommerce.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.Ecommerce.models.Cart;
import com.example.Ecommerce.models.CartProduct;
import com.example.Ecommerce.models.Category;
import com.example.Ecommerce.models.Product;
import com.example.Ecommerce.models.UserInfo;
import com.example.Ecommerce.repository.CartProductRepo;
import com.example.Ecommerce.repository.CartRepo;
import com.example.Ecommerce.repository.CategoryRepo;
import com.example.Ecommerce.repository.ProductRepo;
import com.example.Ecommerce.repository.UserInfoRepository;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    UserInfoRepository userRepo;
    @Autowired
    ProductRepo productRepo;
    @Autowired
    CartProductRepo cartProductRepo;
    @Autowired
    CartRepo cartRepo;
    @Autowired
    CategoryRepo categoryRepo;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        loadUserDate();
        loadData();
    }

    private void loadUserDate() {
        userRepo.save(new UserInfo("jack", passwordEncoder.encode("pass_word"), "CONSUMER"));
        userRepo.save(new UserInfo("bob", passwordEncoder.encode("pass_word"), "CONSUMER"));
        userRepo.save(new UserInfo("apple", passwordEncoder.encode("pass_word"), "SELLER"));
        userRepo.save(new UserInfo("glaxo", passwordEncoder.encode("pass_word"), "SELLER"));

        System.out.println("Users Data got loaded in DB");
    }

    private void loadData() {
        Category cat1 = new Category("Fashion");
        Category cat2 = new Category("Electronics");
        Category cat3 = new Category("Books");
        Category cat4 = new Category("Groceries");
        Category cat5 = new Category("Medicines");

        categoryRepo.save(cat1);
        categoryRepo.save(cat2);
        categoryRepo.save(cat3);
        categoryRepo.save(cat4);
        categoryRepo.save(cat5);

        System.out.println("Category data got loaded in DB");

        UserInfo user3 = userRepo.findById(3).orElseThrow(() -> new RuntimeException("User not found"));
        UserInfo user4 = userRepo.findById(4).orElseThrow(() -> new RuntimeException("User not found"));

        Category cate1 = categoryRepo.findById(2).orElseThrow(() -> new RuntimeException("Category not found"));
        Category cate2 = categoryRepo.findById(5).orElseThrow(() -> new RuntimeException("Category not found"));

        Product product1 = new Product("Apple iPad 10.2 8th Gen WiFi iOS Tablet", 29190, user3, cate1);
        Product product2 = new Product("Crocin pain relief tablet", 10, user4, cate2);

        productRepo.save(product1);
        productRepo.save(product2);

        System.out.println("Product Data got loaded in DB");

        UserInfo user1 = userRepo.findById(1).orElseThrow(() -> new RuntimeException("user not found"));
        UserInfo user2 = userRepo.findById(2).orElseThrow(() -> new RuntimeException("user not found"));

        Cart cart1 = new Cart(20.0, user1);
        Cart cart2 = new Cart(0.0, user2);

        cartRepo.save(cart1);
        cartRepo.save(cart2);

        System.out.println("Cart data got loaded in DB");

        Product savedProduct1 = productRepo.findById(product1.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
        Product savedProduct2 = productRepo.findById(product2.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartProduct cartProduct1 = new CartProduct(cart1, savedProduct2, 2);

        cartProductRepo.save(cartProduct1);

        System.out.println("CartProduct Data got loaded in DB");
    }
}
