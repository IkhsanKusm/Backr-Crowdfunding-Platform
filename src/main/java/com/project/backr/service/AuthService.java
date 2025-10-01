package com.project.backr.service;

import com.project.backr.dto.auth.LoginRequest;
import com.project.backr.dto.auth.LoginResponse;
import com.project.backr.dto.auth.RegisterRequest;

public interface AuthService {
    void register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}
