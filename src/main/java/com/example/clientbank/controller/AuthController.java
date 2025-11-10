package com.example.clientbank.controller;

import com.example.clientbank.model.User;
import com.example.clientbank.repository.UserRepository;
import com.example.clientbank.security.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          UserDetailsService userDetailsService,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        log.info("Attempting to register user: {}", user.getUsername());
        if (userRepository.existsByUsername(user.getUsername())) {
            log.info("Registration failed: username '{}' already exists", user.getUsername());
            return ResponseEntity.badRequest().body("Username already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        log.info("User '{}' registered successfully", user.getUsername());
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        log.info("Attempting login for user: {}", user.getUsername());
        try {
            UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
            if (!passwordEncoder.matches(user.getPassword(), userDetails.getPassword())) {
                log.info("Login failed: invalid credentials for user '{}'", user.getUsername());
                return ResponseEntity.status(401).body("Invalid credentials");
            }
            String token = jwtUtil.generateToken(userDetails.getUsername());
            log.info("Login successful for user '{}'", user.getUsername());
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            log.warn("Login error for user '{}': {}", user.getUsername(), e.getMessage());
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}

