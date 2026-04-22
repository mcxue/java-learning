package com.learn.controller;

import com.learn.common.Result;
import com.learn.dto.CreateUserRequest;
import com.learn.dto.UpdateUserRequest;
import com.learn.dto.UserResponse;
import com.learn.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户接口层
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 创建用户
     * POST /api/users
     */
    @PostMapping
    public Result<UserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        UserResponse user = userService.createUser(request);
        return Result.success("创建成功", user);
    }

    /**
     * 根据ID查询用户
     * GET /api/users/{id}
     */
    @GetMapping("/{id}")
    public Result<UserResponse> getUserById(@PathVariable Long id) {
        UserResponse user = userService.getUserById(id);
        return Result.success(user);
    }

    /**
     * 查询用户列表
     * GET /api/users
     */
    @GetMapping
    public Result<List<UserResponse>> listUsers() {
        List<UserResponse> users = userService.listUsers();
        return Result.success(users);
    }

    /**
     * 修改用户
     * PUT /api/users
     */
    @PutMapping
    public Result<UserResponse> updateUser(@Valid @RequestBody UpdateUserRequest request) {
        UserResponse user = userService.updateUser(request);
        return Result.success("修改成功", user);
    }

    /**
     * 删除用户
     * DELETE /api/users/{id}
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return Result.<Void>success("删除成功", null);
    }
}
