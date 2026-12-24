package com.spring_ecomm_backend.service;

import com.spring_ecomm_backend.dto.RegisterRequest;
import com.spring_ecomm_backend.model.User;
import com.spring_ecomm_backend.repository.UserRepository;
import com.spring_ecomm_backend.service.cartService.CartService;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CartService cartService;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder ,
                       @Lazy CartService cartService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.cartService = cartService;
    }

    public User register(RegisterRequest request){
        if(userRepository.findByEmail(request.getEmail()).isPresent() ){
            throw new RuntimeException("Username already exist:"+ request.getEmail());
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setRole("USER");

        User savedUser = userRepository.save(user);
        cartService.createCart(savedUser);

        return  savedUser;
    }
}
