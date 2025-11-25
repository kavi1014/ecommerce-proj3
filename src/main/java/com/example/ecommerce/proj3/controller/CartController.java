package com.example.ecommerce.proj3.controller;

import com.example.ecommerce.proj3.model.CartItem;
import com.example.ecommerce.proj3.model.User;
import com.example.ecommerce.proj3.service.CartService;
import com.example.ecommerce.proj3.service.UserService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
   private final CartService cartService;
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<CartItem>> getCart(@AuthenticationPrincipal UserDetails ud) {
        User user = userService.findByEmail(ud.getUsername()).orElseThrow();
        return ResponseEntity.ok(cartService.getCartForUser(user));
    }

    @PostMapping("/add")
public String addToCart(@AuthenticationPrincipal UserDetails ud,
                        @RequestParam Long productId,
                        @RequestParam int qty) {

    User user = userService.findByEmail(ud.getUsername())
            .orElseThrow(() -> new RuntimeException("User not found"));

    cartService.addToCart(user, productId, qty);

    return "redirect:/cart";
}


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable Long id) { 
        cartService.remove(id); 
        return ResponseEntity.ok().build(); }
}
