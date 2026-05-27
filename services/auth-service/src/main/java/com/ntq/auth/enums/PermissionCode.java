package com.ntq.auth.enums;

/**
 * Enum representing different permission codes in the system.
 * Ý nghĩa:
 *   USER_READ: đọc thông tin người dùng
 *   USER_CREATE: tạo người dùng mới
 *   USER_UPDATE: cập nhật thông tin người dùng
 *   USER_DELETE: xóa người dùng
 *   còn lại tương tự cho ROLE, PERMISSION, POLICY, PRODUCT, ORDER, REPORT, DASHBOARD
 */
public enum PermissionCode {
    USER_READ,
    USER_CREATE,
    USER_UPDATE,
    USER_DELETE,

    ROLE_READ,
    ROLE_CREATE,
    ROLE_UPDATE,
    ROLE_DELETE,

    PERMISSION_READ,
    PERMISSION_CREATE,
    PERMISSION_UPDATE,
    PERMISSION_DELETE,

    POLICY_READ,
    POLICY_CREATE,
    POLICY_UPDATE,
    POLICY_DELETE,

    PRODUCT_READ,
    PRODUCT_CREATE,
    PRODUCT_UPDATE,
    PRODUCT_DELETE,

    ORDER_READ,
    ORDER_CREATE,
    ORDER_UPDATE,
    ORDER_CANCEL,

    REPORT_READ,
    DASHBOARD_READ
}