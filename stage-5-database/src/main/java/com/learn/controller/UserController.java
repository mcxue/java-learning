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
        return Result.success("删除成功", null);
    }

    // =============== 自定义查询接口 ===============
    /**
     * 根据用户名模糊查询
     * GET /api/users/search?keyword=张
     */
    @GetMapping("/search")
    public Result<List<UserResponse>> searchByUsername(@RequestParam String keyword) {
        List<UserResponse> users = userService.searchByUsername(keyword);
        return Result.success(users);
    }

    /**
     * 查询年龄区间用户
     * GET /api/users/age-range?minAge=20&maxAge=30
     */
    @GetMapping("/age-range")
    public Result<List<UserResponse>> listByAgeRange(
            @RequestParam Integer minAge,
            @RequestParam Integer maxAge) {
        List<UserResponse> users = userService.listByAgeRange(minAge, maxAge);
        return Result.success(users);
    }

    /**
     * 查询年龄大于等于指定值的用户数量
     * GET /api/users/count-age-gte?age=18
     */
    @GetMapping("/count-age-gte")
    public Result<Long> countByAgeGte(@RequestParam Integer age) {
        Long count = userService.countByAgeGte(age);
        return Result.success(count);
    }
}
