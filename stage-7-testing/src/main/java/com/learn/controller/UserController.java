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
 * 注意：接收DTO参数时必须加@Valid注解，才会触发参数校验
 */
@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 创建用户
     * @Valid 注解会触发CreateUserRequest里的所有校验规则
     */
    @PostMapping
    public Result<UserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        UserResponse user = userService.createUser(request);
        return Result.success("创建成功", user);
    }

    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    public Result<UserResponse> getUserById(@PathVariable Long id) {
        UserResponse user = userService.getUserById(id);
        return Result.success(user);
    }

    /**
     * 查询用户列表
     */
    @GetMapping
    public Result<List<UserResponse>> listUsers() {
        List<UserResponse> users = userService.listUsers();
        return Result.success(users);
    }

    /**
     * 根据年龄大于等于查询用户列表
     */
    @GetMapping("/age-gte")
    public Result<List<UserResponse>> listUsersByAgeGte(@RequestParam Integer age) {
        List<UserResponse> users = userService.listUsersByAgeGte(age);
        return Result.success(users);
    }

    /**
     * 更新用户
     * @Valid 注解触发UpdateUserRequest的校验规则
     */
    @PutMapping
    public Result<UserResponse> updateUser(@Valid @RequestBody UpdateUserRequest request) {
        UserResponse user = userService.updateUser(request);
        return Result.success("更新成功", user);
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return Result.success("删除成功", null);
    }
}
