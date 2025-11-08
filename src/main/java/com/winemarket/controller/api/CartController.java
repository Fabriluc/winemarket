package com.winemarket.controller.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.winemarket.dto.CartDTO;
import com.winemarket.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;
    public CartController(CartService cartService){ this.cartService = cartService; }

    @GetMapping
    public CartDTO getCart(@RequestParam(required = false) String user){
        return cartService.getCartFor(user);
    }

    @PostMapping
    public ResponseEntity<?> saveCart(@RequestParam(required = false) String user, @RequestBody CartDTO cart){
        cartService.saveCartFor(user, cart);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<?> clearCart(@RequestParam(required = false) String user){
        cartService.clearCartFor(user);
        return ResponseEntity.ok().build();
    }
}
