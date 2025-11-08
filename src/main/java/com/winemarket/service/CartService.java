package com.winemarket.service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.winemarket.dto.CartDTO;

@Service
public class CartService {
    private final Map<String, CartDTO> carts = new ConcurrentHashMap<>();

    public CartDTO getCartFor(String userEmail){
        return carts.computeIfAbsent(userEmail == null ? "anonymous" : userEmail, k -> new CartDTO());
    }

    public void saveCartFor(String userEmail, CartDTO cart){
        carts.put(userEmail == null ? "anonymous" : userEmail, cart);
    }

    public void clearCartFor(String userEmail){
        carts.remove(userEmail == null ? "anonymous" : userEmail);
    }
}
