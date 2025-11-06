package com.example.clientbank.service;

import com.example.clientbank.model.User;
import com.example.clientbank.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class UserDetailsServiceImplTest {

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldLoadUserByUsername() {
        User user = new User();
        user.setUsername("olena");
        user.setPassword("encoded");

        when(userRepository.findByUsername("olena")).thenReturn(Optional.of(user));

        UserDetails result = userDetailsService.loadUserByUsername("olena");

        assertThat(result.getUsername()).isEqualTo("olena");
        assertThat(result.getPassword()).isEqualTo("encoded");
    }

    @Test
    void shouldThrowIfUserNotFound() {
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class, () -> {
            userDetailsService.loadUserByUsername("unknown");
        });
    }
}

