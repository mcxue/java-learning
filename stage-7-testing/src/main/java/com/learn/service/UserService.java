package com.learn.service;

import com.learn.dto.CreateUserRequest;
import com.learn.dto.UpdateUserRequest;
import com.learn.dto.UserResponse;
import com.learn.entity.User;
import com.learn.exception.BusinessException;
import com.learn.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户业务层，处理业务逻辑和业务校验
 */
@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    /**
     * 创建用户
     */
    public UserResponse createUser(CreateUserRequest request) {
        // 业务校验：用户名是否已存在
        User existUser = userRepository.findByUsername(request.getUsername());
        if (existUser != null) {
            throw new BusinessException(400, "用户名已存在");
        }
        // 业务校验：邮箱是否已存在
        existUser = userRepository.findByEmail(request.getEmail());
        if (existUser != null) {
            throw new BusinessException(400, "邮箱已存在");
        }
        // 业务校验：手机号是否已存在（如果传了手机号）
        if (request.getPhone() != null) {
            existUser = userRepository.findByPhone(request.getPhone());
            if (existUser != null) {
                throw new BusinessException(400, "手机号已存在");
            }
        }

        // DTO转Entity
        User user = new User();
        BeanUtils.copyProperties(request, user);

        // 保存到数据库
        user = userRepository.save(user);

        // Entity转Response返回
        return convertToResponse(user);
    }

    /**
     * 根据ID查询用户
     */
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "用户不存在"));
        return convertToResponse(user);
    }

    /**
     * 查询所有用户
     */
    public List<UserResponse> listUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * 更新用户
     */
    public UserResponse updateUser(UpdateUserRequest request) {
        // 校验用户是否存在
        User user = userRepository.findById(request.getId())
                .orElseThrow(() -> new BusinessException(404, "用户不存在"));

        // 校验用户名是否被其他用户占用
        User existUser = userRepository.findByUsername(request.getUsername());
        if (existUser != null && !existUser.getId().equals(request.getId())) {
            throw new BusinessException(400, "用户名已存在");
        }

        // 校验邮箱是否被其他用户占用
        existUser = userRepository.findByEmail(request.getEmail());
        if (existUser != null && !existUser.getId().equals(request.getId())) {
            throw new BusinessException(400, "邮箱已存在");
        }

        // 校验手机号是否被其他用户占用
        if (request.getPhone() != null) {
            existUser = userRepository.findByPhone(request.getPhone());
            if (existUser != null && !existUser.getId().equals(request.getId())) {
                throw new BusinessException(400, "手机号已存在");
            }
        }

        // 复制属性到Entity
        BeanUtils.copyProperties(request, user);

        // 保存更新
        user = userRepository.save(user);

        return convertToResponse(user);
    }

    /**
     * 删除用户
     */
    public void deleteUser(Long id) {
        // 校验用户是否存在
        if (!userRepository.existsById(id)) {
            throw new BusinessException(404, "用户不存在");
        }
        userRepository.deleteById(id);
    }

    /**
     * 根据年龄大于等于查询用户列表
     */
    public List<UserResponse> listUsersByAgeGte(Integer age) {
        return userRepository.findByAgeGreaterThanEqual(age).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Entity转Response，过滤敏感字段（比如密码）
     */
    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        BeanUtils.copyProperties(user, response);
        return response;
    }
}
