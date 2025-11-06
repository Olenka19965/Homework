package com.example.clientbank.controller;

import com.example.clientbank.model.User;
import com.example.clientbank.repository.UserRepository;
import com.example.clientbank.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        this.jwtUtil = jwtUtil;}

        @PostMapping("/register")
        public ResponseEntity<String> register (@RequestBody User user){
            if (userRepository.existsByUsername(user.getUsername())) {
                return ResponseEntity.badRequest().body("Username already exists");
            }
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userRepository.save(user);
            return ResponseEntity.ok("User registered successfully");
        }
        @PostMapping("/login")
        public ResponseEntity<String> login (@RequestBody User user){
            try {
                UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
                if (!passwordEncoder.matches(user.getPassword(), userDetails.getPassword())) {
                    return ResponseEntity.status(401).body("Invalid credentials");
                }
                String token = jwtUtil.generateToken(userDetails.getUsername());
                return ResponseEntity.ok(token);
            } catch (Exception e) {
                return ResponseEntity.status(401).body("Invalid credentials");
            }
        }
    }
