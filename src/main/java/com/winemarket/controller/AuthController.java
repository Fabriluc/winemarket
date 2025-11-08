package com.winemarket.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.winemarket.dto.*;
import com.winemarket.model.User;
import com.winemarket.service.UserService;
import com.winemarket.security.jwt.JwtTokenProvider;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtTokenProvider tokenProvider;

    public AuthController(UserService userService, JwtTokenProvider tokenProvider){
        this.userService = userService;
        this.tokenProvider = tokenProvider;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req){
        User u = userService.register(req.getNombre(), req.getEmail(), req.getPassword(), req.getRol());
        return ResponseEntity.ok(u);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req){
        var opt = userService.authenticate(req.getEmail(), req.getPassword());
        if (opt.isPresent()) {
            User user = opt.get();
            String token = tokenProvider.generateToken(user);
            return ResponseEntity.ok(new AuthResponse(token));
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}
