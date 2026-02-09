package com.example.Ecommerce.controller;

import java.security.Principal;
//import java.util.Locale.Category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.InvalidDataAccessApiUsageException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.security.web.bind.annotation.AuthenticationPrincipal;
//import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

import com.example.Ecommerce.config.UserInfoUserDetails;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/auth/consumer")
public class ConsumerController {
    @Autowired
    CartRepo crRepo;

    @Autowired
    CategoryRepo cgryRepo;

    @Autowired
    UserInfoRepository urRepo;

    @Autowired
    ProductRepo prRepo;

    @Autowired
    CartProductRepo cpRepo;

    public UserInfo getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserInfoUserDetails userService = (UserInfoUserDetails) auth.getPrincipal();
        return urRepo.findById(userService.getUserId()).orElse(null);
    }

    // @GetMapping("/cart")
    // public ResponseEntity<Object> getCart(@AuthenticationPrincipal UserDetails
    // details) {
    // if (details.getUsername().equals("SELLER")) {
    // System.out.println("SELLER logged in");
    // }
    // if
    // (urRepo.findByUsername(details.getUsername()).get().getRole().equals("CONSUMER"))
    // {

    // System.out.println("CONSUMER logged in" +
    // urRepo.findByUsername(details.getUsername()).get().getUserId());
    // }
    // UserInfo current = getCurrentUser();
    // if (current.getRole().equals("CONSUMER")) {
    // System.out.println("CONSUMER logged in - controller-current user");
    // }
    // if (current.getRole().equals("SELLER")) {
    // return ResponseEntity.status(403).body("Only consumer allowed");
    // }

    // // if (details == null) {
    // // return ResponseEntity.status(401).body("User not authenticated");
    // // }
    // Cart cart = crRepo.findByUserUsername(details.getUsername());
    // return ResponseEntity.ok(cart);

    // }

    @GetMapping("/cart")
    public ResponseEntity<Object> getCart(@AuthenticationPrincipal UserDetails details, Principal principal) {
        // String username = principal.getName();
        // Cart cart = crRepo.findByUserUsername(username).orElse(null);
        Cart cart = crRepo.findByUserUsername(details.getUsername()).orElse(null);
        if (cart == null) {
            return ResponseEntity.status(404).body("No cart for this user");
        }
        return ResponseEntity.ok(cart);
        // return null;
    }

    @PostMapping("/cart")
    public ResponseEntity<Object> postCart(@AuthenticationPrincipal UserDetails details, @RequestBody Product product) {
        Cart cart = crRepo.findByUserUsername(details.getUsername()).orElse(null);
        CartProduct cproduct = cart.getCartProducts().stream()
                .filter(cp -> cp.getProduct().getProductId() == product.getProductId()).findFirst().orElse(null);
        if (cproduct != null) {
            return ResponseEntity.status(409).build();
        }
        Category cgry = cgryRepo.findByCategoryName(product.getCategory().getCategoryName()).orElse(null);
        if (cgry == null) {
            Category saved = cgryRepo.save(product.getCategory());
            product.setCategory(saved);
        } else {
            product.setCategory(cgry);
        }
        CartProduct newCp = new CartProduct();
        newCp.setCart(cart);
        newCp.setProduct(product);
        newCp.setQuantity(1);
        cart.getCartProducts().add(newCp);
        cpRepo.save(newCp);
        crRepo.save(cart);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/cart")
    public ResponseEntity<Object> putCart(@AuthenticationPrincipal UserDetails details,
            @RequestBody CartProduct cartProd) {
        UserInfo user = urRepo.findByUsername(details.getUsername()).orElse(null);
        Cart cart = crRepo.findByUserUsername(details.getUsername()).orElse(null);
        if (cart == null) {
            return ResponseEntity.notFound().build();
        }
        if (cartProd.getQuantity() == 0) {
            try {
                cpRepo.deleteByCartUserUserIdAndProductProductId(user.getUserId(),
                        cartProd.getProduct().getProductId());
                return ResponseEntity.ok().build();
            } catch (Exception e) {
                return ResponseEntity.notFound().build();
            }
        }
        CartProduct cartpro = cart.getCartProducts().stream()
                .filter(cp -> cp.getProduct().getProductId() == cartProd.getProduct().getProductId())
                .findFirst().orElse(null);
        if (cartpro == null) {
            Category cgry = cgryRepo.findByCategoryName(cartProd.getProduct().getCategory().getCategoryName())
                    .orElse(null);
            if (cgry == null) {
                Category saved = cgryRepo.save(cartProd.getProduct().getCategory());
                cartProd.getProduct().setCategory(saved);
            } else {
                cartProd.getProduct().setCategory(cgry);
            }
            cartProd.setCart(cart);
            cpRepo.save(cartProd);
            prRepo.save(cartProd.getProduct());
            return ResponseEntity.ok().build();
        } else {
            cartpro.setQuantity(cartProd.getQuantity());
            prRepo.save(cartpro.getProduct());
            cpRepo.save(cartpro);
            return ResponseEntity.ok().build();
        }
    }
    //End point of delete
    @DeleteMapping("/cart")
    public ResponseEntity<Object> deleteCart(@AuthenticationPrincipal UserDetails details,
            @RequestBody Product product) {
        System.out.println("Deleting cart item");
        try {
            UserInfo user = urRepo.findByUsername(details.getUsername()).orElse(null);
            Cart cart = crRepo.findByUserUsername(details.getUsername()).orElse(null);
            if (cart == null) {
                System.out.println("Cart not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            CartProduct cproduct = cart.getCartProducts().stream()
                    .filter(cp -> cp.getProduct().getProductId() == product.getProductId())
                    .findFirst().orElse(null);
            if (cproduct == null) {
                System.out.println("Product not found in cart");
                return ResponseEntity.status(404).build();
            } else {
                cpRepo.deleteByCartUserUserIdAndProductProductId(user.getUserId(), product.getProductId());
                System.out.println("Product deleted from cart");
                return ResponseEntity.ok().build();
            }
        } catch (InvalidDataAccessApiUsageException e) {
            System.out.println("Invalid data access: " + e.getMessage());
            return ResponseEntity.status(404).build();
        }
    }

}
