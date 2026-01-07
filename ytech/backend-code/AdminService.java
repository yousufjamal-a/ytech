package com.ytech.backend.service;

import com.ytech.backend.entity.User;
import com.ytech.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public Optional<User> authenticate(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(password, user.getPassword()) && 
                "ADMIN".equals(user.getRole())) {
                return Optional.of(user);
            }
        }
        
        return Optional.empty();
    }

    public String generateToken(User user) {
        return jwtService.generateToken(user.getUsername());
    }
}

