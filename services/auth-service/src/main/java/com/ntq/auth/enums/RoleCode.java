package com.ntq.auth.enums;

/**
 * Enum representing different role codes in the system.
 * Ý nghĩa:
    SUPER_ADMIN: toàn quyền, bypass gần như mọi policy
    ADMIN: quản trị hệ thống
    STAFF: nhân viên vận hành
    USER: người dùng thường
    GUEST: chưa đăng nhập hoặc limited access
 */
public enum RoleCode {
    SUPER_ADMIN,
    ADMIN,
    STAFF,
    USER,
    GUEST
}
