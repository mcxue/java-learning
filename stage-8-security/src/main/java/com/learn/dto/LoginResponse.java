package com.learn.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 登录响应DTO
 */
@Data
@AllArgsConstructor
public class LoginResponse {
    /**
     * JWT Token，后续请求要放在请求头Authorization里，格式：Bearer <token>
     */
    private String token;

    /**
     * 用户信息
     */
    private UserResponse userInfo;
}
