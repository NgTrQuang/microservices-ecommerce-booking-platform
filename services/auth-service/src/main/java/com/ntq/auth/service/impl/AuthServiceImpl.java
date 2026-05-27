package com.ntq.auth.service.impl;

import com.ntq.auth.dto.request.LoginRequest;
import com.ntq.auth.dto.request.RegisterRequest;
import com.ntq.auth.dto.request.RefreshTokenRequest;
import com.ntq.auth.dto.response.AuthResponse;
import com.ntq.auth.dto.response.RegisterResponse;
import com.ntq.auth.entity.Role;
import com.ntq.auth.entity.User;
import com.ntq.auth.entity.RefreshToken;
import com.ntq.auth.enums.RoleCode;
import com.ntq.auth.repository.RoleRepository;
import com.ntq.auth.repository.UserRepository;
import com.ntq.auth.repository.RefreshTokenRepository;
import com.ntq.auth.security.jwt.JwtService;
import com.ntq.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;

    @Override
    public RegisterResponse register(RegisterRequest request) {
        String email = request.getEmail().trim().toLowerCase();
        String username = request.getUsername().trim().toLowerCase();
        String fullName = request.getFullName().trim();
        
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists - Email đã tồn tại");
        }

        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("Username already exists - Username đã tồn tại");
        }

        Role userRole = roleRepository.findByCode(RoleCode.USER)
                .orElseThrow();
        
        User user = User.builder()
                .email(email)
                .username(username)
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .fullName(fullName)
                .roles(Set.of(userRole))
                .build();

        userRepository.save(user);
        return RegisterResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .username(user.getUsername())
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        String credential = request.getUsernameOrEmail()
                .trim()
                .toLowerCase();
        User user = userRepository.findByUsernameOrEmail(credential, credential)
                .orElseThrow(() -> new RuntimeException("Invalid credentials - Thông tin đăng nhập không hợp lệ"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash()
        )) {
            throw new RuntimeException("Invalid credentials - Thông tin đăng nhập không hợp lệ");
        }

        String accessToken = jwtService.generateAccessToken(user.getUsername());
        String refreshTokenValue = jwtService.generateRefreshToken(user.getUsername());

        RefreshToken refreshToken = RefreshToken.builder()
                .token(refreshTokenValue)
                .user(user)
                .expiresAt(Instant.now().plusSeconds(7 * 24 * 60 * 60))
                .revoked(false)
                .build();

        refreshTokenRepository.save(refreshToken);
        
        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshTokenValue)
                .tokenType("Bearer")
                .build();
    }

    @Override
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        RefreshToken storedToken = refreshTokenRepository
                .findByToken(request.getRefreshToken())
                .orElseThrow(() ->
                        new RuntimeException("Refresh token not found"));

        if (Boolean.TRUE.equals(storedToken.getRevoked())) {
                throw new RuntimeException("Refresh token revoked");
        }

        if (storedToken.getExpiresAt().isBefore(Instant.now())) {
                throw new RuntimeException("Refresh token expired");
        }

        String username = jwtService.extractUsername(
                request.getRefreshToken()
        );

        if (!jwtService.isTokenValid(
                request.getRefreshToken(),
                username
        )) {
                throw new RuntimeException("Invalid refresh token");
        }

        String newAccessToken =
                jwtService.generateAccessToken(username);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(request.getRefreshToken())
                .tokenType("Bearer")
                .build();
    }

    @Override
    public void logout(RefreshTokenRequest request) {
        RefreshToken token = refreshTokenRepository
                .findByToken(request.getRefreshToken())
                .orElseThrow(() ->
                        new RuntimeException("Refresh token not found"));

        if (!token.getRevoked()) {
                token.setRevoked(true);
                token.setRevokedAt(Instant.now());
                token.setRevokedReason("LOGOUT");
                refreshTokenRepository.save(token);
        }
    }
}