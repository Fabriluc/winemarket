package com.winemarket.service;

import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.winemarket.model.*;
import com.winemarket.repository.OrderRepository;
import com.winemarket.repository.VinoRepository;
import com.winemarket.repository.UserRepository;
import com.winemarket.dto.CartDTO;
import com.winemarket.dto.CartItemDTO;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final VinoRepository vinoRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, VinoRepository vinoRepository, UserRepository userRepository){
        this.orderRepository = orderRepository;
        this.vinoRepository = vinoRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Optional<Order> createOrderFromCart(String userEmail, CartDTO cart){
        User user = null;
        if(userEmail != null) user = userRepository.findByEmail(userEmail).orElse(null);

        Order order = new Order();
        order.setUser(user);
        order.setEstado("PENDING");
        double total = 0.0;
        for (CartItemDTO item : cart.getItems()){
            // normalize vino id to String (safe if item.getVinoId() is already String or numeric)
            String vinoId = item.getVinoId() == null ? null : String.valueOf(item.getVinoId());
            if (vinoId == null) return Optional.empty();
            Optional<Vino> vOpt = vinoRepository.findById(vinoId);
            if (vOpt.isEmpty()) return Optional.empty();
            Vino v = vOpt.get();
            if (v.getStock() == null || v.getStock() < item.getCantidad()) {
                return Optional.empty(); // stock insufficient - simple handling
            }
            // decrement stock
            v.setStock(v.getStock() - item.getCantidad());
            vinoRepository.save(v);

            OrderItem oi = new OrderItem();
            oi.setVinoId(v.getId());
            oi.setNombre(v.getNombre());
            oi.setPrecio(v.getPrecio());
            oi.setCantidad(item.getCantidad());
            order.getItems().add(oi);
            total += v.getPrecio() * item.getCantidad();
        }
        order.setTotal(total);
        Order saved = orderRepository.save(order);
        return Optional.of(saved);
    }
}
