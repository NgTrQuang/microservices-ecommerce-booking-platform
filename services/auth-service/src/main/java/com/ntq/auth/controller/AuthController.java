package com.ntq.auth.controller;

import com.ntq.auth.dto.request.LoginRequest;
import com.ntq.auth.dto.request.RegisterRequest;
import com.ntq.auth.dto.request.RefreshTokenRequest;
import com.ntq.auth.dto.response.ApiResponse;
import com.ntq.auth.dto.response.AuthResponse;
import com.ntq.auth.dto.response.RegisterResponse;
import com.ntq.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse<RegisterResponse> register(
        @RequestBody @Valid RegisterRequest request
    ) {
        RegisterResponse response = authService.register(request);
        return ApiResponse.<RegisterResponse>builder()
                .success(true)
                .message("Register success - Đăng ký thành công")
                .data(response)
                .build();
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(
        @RequestBody @Valid LoginRequest request
    ) {
        AuthResponse response = authService.login(request);
        return ApiResponse.<AuthResponse>builder()
                .success(true)
                .message("Login success - Đăng nhập thành công")
                .data(response)
                .build();
    }

    @PostMapping("/refresh")
    public AuthResponse refreshToken(
        @RequestBody RefreshTokenRequest request
    ) {
        return authService.refreshToken(request);
    }

    @PostMapping("/logout")
    public ApiResponse<String> logout(
        @RequestBody RefreshTokenRequest request
    ) {
        authService.logout(request);
        return ApiResponse.<String>builder()
                .success(true)
                .message("Logout success - Đăng xuất thành công")
                .data(null)
                .build();
    }
}