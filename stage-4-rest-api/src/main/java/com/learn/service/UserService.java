package com.learn.service;

import com.learn.dto.CreateUserRequest;
import com.learn.dto.UpdateUserRequest;
import com.learn.dto.UserResponse;
import com.learn.entity.User;
import com.learn.exception.BusinessException;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * 用户业务层
 */
@Service
public class UserService {
    // 模拟数据库存储
    private final Map<Long, User> userMap = new HashMap<>();
    // 自增ID生成器
    private final AtomicLong idGenerator = new AtomicLong(1);

    /**
     * 创建用户
     */
    public UserResponse createUser(CreateUserRequest request) {
        // 检查用户名是否已存在
        boolean exists = userMap.values().stream()
                .anyMatch(user -> user.getUsername().equals(request.getUsername()));
        if (exists) {
            throw new BusinessException(400, "用户名已存在");
        }

        User user = new User();
        BeanUtils.copyProperties(request, user);
        user.setId(idGenerator.getAndIncrement());
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());

        userMap.put(user.getId(), user);
        return convertToResponse(user);
    }

    /**
     * 根据ID查询用户
     */
    public UserResponse getUserById(Long id) {
        User user = userMap.get(id);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        return convertToResponse(user);
    }

    /**
     * 查询用户列表
     */
    public List<UserResponse> listUsers() {
        return userMap.values().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * 修改用户
     */
    public UserResponse updateUser(UpdateUserRequest request) {
        User user = userMap.get(request.getId());
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }

        // 检查用户名是否已被其他用户使用
        boolean exists = userMap.values().stream()
                .anyMatch(u -> !u.getId().equals(request.getId()) 
                        && u.getUsername().equals(request.getUsername()));
        if (exists) {
            throw new BusinessException(400, "用户名已存在");
        }

        BeanUtils.copyProperties(request, user);
        user.setUpdateTime(LocalDateTime.now());
        userMap.put(user.getId(), user);
        return convertToResponse(user);
    }

    /**
     * 删除用户
     */
    public void deleteUser(Long id) {
        if (!userMap.containsKey(id)) {
            throw new BusinessException(404, "用户不存在");
        }
        userMap.remove(id);
    }

    /**
     * 实体类转响应DTO
     */
    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        BeanUtils.copyProperties(user, response);
        return response;
    }
}
