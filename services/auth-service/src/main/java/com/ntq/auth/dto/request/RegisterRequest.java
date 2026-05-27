package com.ntq.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    
    @NotBlank(message = "Email is required - Email không được để trống")
    @Email(message = "Invalid email format - Định dạng email không hợp lệ")
    @Size(max = 255)
    private String email;

    @NotBlank(message = "Username is required - Tên người dùng không được để trống")
    @Size(min = 3, max = 50)
    private String username;

    @NotBlank(message = "Password is required - Mật khẩu không được để trống")
    @Size(min = 8, max = 100)
    private String password;

    @NotBlank(message = "Full name is required - Họ và tên không được để trống")
    @Size(max = 100)
    private String fullName;
}
