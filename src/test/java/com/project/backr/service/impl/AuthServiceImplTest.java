package com.project.backr.service.impl;

import com.project.backr.dto.auth.LoginRequest;
import com.project.backr.dto.auth.LoginResponse;
import com.project.backr.dto.auth.RegisterRequest;
import com.project.backr.entity.Role;
import com.project.backr.entity.User;
import com.project.backr.repository.UserRepository;
import com.project.backr.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtService jwtService;
    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldRegisterUserSuccessfully() {
        // Given
        RegisterRequest request = new RegisterRequest("Test User", "test@example.com", "password");
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");

        // When
        authService.register(request);

        // Then
        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());
        User savedUser = userCaptor.getValue();

        assertEquals("Test User", savedUser.getFullName());
        assertEquals("test@example.com", savedUser.getEmail());
        assertEquals("encodedPassword", savedUser.getPassword());
        assertEquals(Role.SUPPORTER, savedUser.getRole());
    }

    @Test
    void shouldLoginUserSuccessfullyAndReturnToken() {
        // Given
        LoginRequest request = new LoginRequest("test@example.com", "password");
        User mockUser = new User("123", "test@example.com", "encodedPassword", "Test User", Role.SUPPORTER);
        Authentication mockAuthentication = mock(Authentication.class);

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(mockAuthentication);
        when(userRepository.findByEmail("test@example.com")).thenReturn(Optional.of(mockUser));
        when(jwtService.generateToken(mockUser)).thenReturn("jwt-token-123");

        // When
        LoginResponse response = authService.login(request);

        // Then
        assertNotNull(response);
        assertEquals("jwt-token-123", response.getToken());
        assertEquals("test@example.com", response.getEmail());
        assertEquals("SUPPORTER", response.getRole());
    }
}