package com.ntq.auth.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import com.ntq.auth.dto.response.ApiResponse;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<Object>> handleUnauthorizedException(
            UnauthorizedException e
    ) {
        return ResponseEntity.status(401).body(
                ApiResponse.builder()
                        .success(false)
                        .message(e.getMessage())
                        .data(null)
                        .build()
        );
    }

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ApiResponse<Object>> handleForbiddenException(
            ForbiddenException e
    ) {
        return ResponseEntity.status(403).body(
                ApiResponse.builder()
                        .success(false)
                        .message(e.getMessage())
                        .data(null)
                        .build()
        );
    }
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFoundException(
            ResourceNotFoundException e
    ) {
        return ResponseEntity.status(404).body(
                ApiResponse.builder()
                        .success(false)
                        .message(e.getMessage())
                        .data(null)
                        .build()
        );
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiResponse<Object>> handleConflictException(
            ConflictException e
    ) {
        return ResponseEntity.status(409).body(
                ApiResponse.builder()
                        .success(false)
                        .message(e.getMessage())
                        .data(null)
                        .build()
        );
    }
    
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Object>> handleAccessDeniedException(
            AccessDeniedException e
    ) {
        return ResponseEntity.status(403).body(
                ApiResponse.builder()
                        .success(false)
                        .message("Access denied - Không có quyền truy cập")
                        .data(null)
                        .build()
        );
    }

    @ExceptionHandler({MalformedJwtException.class, SignatureException.class})
    public ResponseEntity<ApiResponse<Object>> handleInvalidJwtException(
            Exception e
    ) {
        return ResponseEntity.status(401).body(
                ApiResponse.builder()
                        .success(false)
                        .message("Invalid token - Token không hợp lệ")
                        .data(null)
                        .build()
        );
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<ApiResponse<Object>> handleExpiredJwtException(
            ExpiredJwtException e
    ) {
        return ResponseEntity.status(401).body(
                ApiResponse.builder()
                        .success(false)
                        .message("Token expired - Token đã hết hạn")
                        .data(null)
                        .build()
        );
    }   

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleDataIntegrityViolationException(
            DataIntegrityViolationException e
    ) {
        return ResponseEntity.badRequest().body(
                ApiResponse.builder()
                        .success(false)
                        .message("Database constraint violation - Vi phạm ràng buộc dữ liệu")
                        .data(null)
                        .build()
        );
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Object>> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.badRequest().body(
            ApiResponse.builder()
                .success(false)
                .message(e.getMessage())
                .data(null)
                .build());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        String errorMessage = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .findFirst()
                .orElse("Invalid input provided - Dữ liệu đầu vào không hợp lệ");
                
        return ResponseEntity.badRequest().body(
            ApiResponse.builder()
                .success(false)
                .message(errorMessage)
                .data(null)
                .build());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleException(Exception e) {
        return ResponseEntity.internalServerError().body(
            ApiResponse.builder()
                .success(false)
                .message("An unexpected error occurred - Đã xảy ra lỗi không mong muốn")
                .data(null)
                .build());
    }
}
