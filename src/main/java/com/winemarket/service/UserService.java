package com.winemarket.service;

import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.winemarket.model.User;
import com.winemarket.model.Role;
import com.winemarket.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(String nombre, String email, String rawPassword, String rolStr){
        if(userRepository.existsByEmail(email)) throw new RuntimeException("Email already in use");
        Role rol = Role.valueOf(rolStr.toUpperCase());
        User u = User.builder()
                .nombre(nombre)
                .email(email)
                .password(passwordEncoder.encode(rawPassword))
                .rol(rol)
                .build();
        return userRepository.save(u);
    }

    public Optional<User> findByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public Optional<User> authenticate(String email, String rawPassword) {
        return userRepository.findByEmail(email)
                .filter(user -> passwordEncoder.matches(rawPassword, user.getPassword()));
    }
}
