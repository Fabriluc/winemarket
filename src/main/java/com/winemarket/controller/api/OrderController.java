package com.winemarket.controller.api;

import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.winemarket.dto.CartDTO;
import com.winemarket.model.Order;
import com.winemarket.service.OrderService;
import com.winemarket.service.CartService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;

    public OrderController(OrderService orderService, CartService cartService){
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestParam(required = false) String user){
        CartDTO cart = cartService.getCartFor(user);
        Optional<Order> created = orderService.createOrderFromCart(user, cart);
        if (created.isPresent()){
            cartService.clearCartFor(user);
            return ResponseEntity.ok(created.get());
        } else {
            return ResponseEntity.badRequest().body("Unable to create order (stock or items missing).");
        }
    }
}
