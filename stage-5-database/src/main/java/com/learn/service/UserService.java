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
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户业务层
 */
@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    /**
     * 创建用户
     */
    public UserResponse createUser(CreateUserRequest request) {
        // 校验用户名是否已存在
        User existUser = userRepository.findByUsername(request.getUsername());
        if (existUser != null) {
            throw new BusinessException(400, "用户名已存在");
        }
        // 校验邮箱是否已存在
        existUser = userRepository.findByEmail(request.getEmail());
        if (existUser != null) {
            throw new BusinessException(400, "邮箱已存在");
        }

        User user = new User();
        BeanUtils.copyProperties(request, user);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());

        // 保存到数据库
        user = userRepository.save(user);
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
     * 修改用户
     */
    public UserResponse updateUser(UpdateUserRequest request) {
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

        BeanUtils.copyProperties(request, user);
        user.setUpdateTime(LocalDateTime.now());

        user = userRepository.save(user);
        return convertToResponse(user);
    }

    /**
     * 删除用户
     */
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new BusinessException(404, "用户不存在");
        }
        userRepository.deleteById(id);
    }

    // =============== 自定义查询方法 ===============
    /**
     * 根据用户名模糊查询
     */
    public List<UserResponse> searchByUsername(String keyword) {
        return userRepository.findByUsernameContaining(keyword).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * 查询年龄区间用户
     */
    public List<UserResponse> listByAgeRange(Integer minAge, Integer maxAge) {
        return userRepository.findByAgeBetween(minAge, maxAge).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * 查询年龄大于等于指定值的用户数量
     */
    public Long countByAgeGte(Integer age) {
        return userRepository.countByAgeGreaterThanEqual(age);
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
