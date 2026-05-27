package com.ntq.auth.service;

import com.ntq.auth.dto.request.LoginRequest;
import com.ntq.auth.dto.request.RegisterRequest;
import com.ntq.auth.dto.request.RefreshTokenRequest;
import com.ntq.auth.dto.response.AuthResponse;
import com.ntq.auth.dto.response.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(RefreshTokenRequest request);

    void logout(RefreshTokenRequest request);
}