package com.learn.controller;

import com.learn.common.Result;
import com.learn.dto.LoginRequest;
import com.learn.dto.LoginResponse;
import com.learn.dto.RegisterRequest;
import com.learn.dto.UserResponse;
import com.learn.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 认证接口
 */
@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    /**
     * 用户注册：公开接口，不需要认证
     */
    @PostMapping("/register")
    public Result<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse user = authService.register(request);
        return Result.success("注册成功", user);
    }

    /**
     * 用户登录：公开接口，不需要认证
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return Result.success("登录成功", response);
    }

    /**
     * 获取当前登录用户信息：需要登录认证
     */
    @GetMapping("/me")
    public Result<UserResponse> getCurrentUser() {
        UserResponse user = authService.getCurrentUser();
        return Result.success(user);
    }

    /**
     * 测试普通用户权限接口：需要USER角色
     */
    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public Result<String> testUserRole() {
        return Result.success("普通用户权限测试成功");
    }

    /**
     * 测试管理员权限接口：需要ADMIN角色
     */
    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<String> testAdminRole() {
        return Result.success("管理员权限测试成功");
    }
}
