package com.project.backr.service.impl;

import com.project.backr.dto.auth.LoginRequest;
import com.project.backr.dto.auth.LoginResponse;
import com.project.backr.dto.auth.RegisterRequest;
import com.project.backr.entity.Role;
import com.project.backr.entity.User;
import com.project.backr.repository.UserRepository;
import com.project.backr.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.project.backr.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public void register(RegisterRequest request) {
        User newUser = new User();
        newUser.setFullName(request.getFullName());
        newUser.setEmail(request.getEmail());
        // Enkripsi password sebelum disimpan!
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        // Set role default saat registrasi
        newUser.setRole(Role.SUPPORTER);
        userRepository.save(newUser);
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        // 1. Lakukan autentikasi
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // 2. Jika berhasil, cari user di database
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 3. Generate token JWT
        String token = jwtService.generateToken(user);

        // 4. Kembalikan response
        return LoginResponse.builder()
                .email(user.getEmail())
                .role(user.getRole().name())
                .token(token)
                .build();

    }
}