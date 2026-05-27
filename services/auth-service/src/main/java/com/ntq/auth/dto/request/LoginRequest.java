package com.ntq.auth.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "Username or email is required - Tên người dùng hoặc email không được để trống")
    private String usernameOrEmail;

    @NotBlank(message = "Password is required - Mật khẩu không được để trống")
    private String password;
}