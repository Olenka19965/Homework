package com.example.clientbank.controler;

import com.example.clientbank.controller.AuthController;
import com.example.clientbank.model.User;
import com.example.clientbank.repository.UserRepository;
import com.example.clientbank.security.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class AuthControlerUnitTest {

    @InjectMocks
    private AuthController authController;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private UserDetailsService userDetailsService;

    @Mock
    private JwtUtil jwtUtil;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldRegisterNewUser() {
        User user = new User();
        user.setUsername("olena");
        user.setPassword("plaintext");

        when(userRepository.existsByUsername("olena")).thenReturn(false);
        when(passwordEncoder.encode("plaintext")).thenReturn("encodedPassword");

        ResponseEntity<String> response = authController.register(user);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo("User registered successfully");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void shouldRejectDuplicateUsername() {
        User user = new User();
        user.setUsername("olena");
        user.setPassword("plaintext");

        when(userRepository.existsByUsername("olena")).thenReturn(true);

        ResponseEntity<String> response = authController.register(user);

        assertThat(response.getStatusCodeValue()).isEqualTo(400);
        assertThat(response.getBody()).isEqualTo("Username already exists");
        verify(userRepository, never()).save(any());
    }

    @Test
    void shouldLoginWithValidCredentials() {
        User user = new User();
        user.setUsername("olena");
        user.setPassword("plaintext");

        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername("olena")
                .password("plaintext")
                .authorities("ROLE_USER")
                .build();

        when(userDetailsService.loadUserByUsername("olena")).thenReturn(userDetails);
        when(passwordEncoder.matches("plaintext", "plaintext")).thenReturn(true);
        when(jwtUtil.generateToken("olena")).thenReturn("mocked-jwt-token");

        ResponseEntity<String> response = authController.login(user);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo("mocked-jwt-token");
    }

    @Test
    void shouldRejectInvalidCredentials() {
        User user = new User();
        user.setUsername("olena");
        user.setPassword("wrong");

        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername("olena")
                .password("plaintext")
                .authorities("ROLE_USER")
                .build();

        when(userDetailsService.loadUserByUsername("olena")).thenReturn(userDetails);
        when(passwordEncoder.matches("wrong", "plaintext")).thenReturn(false);

        ResponseEntity<String> response = authController.login(user);

        assertThat(response.getStatusCodeValue()).isEqualTo(401);
        assertThat(response.getBody()).isEqualTo("Invalid credentials");
    }
}



