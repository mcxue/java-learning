package com.learn.service;

import com.learn.dto.LoginRequest;
import com.learn.dto.LoginResponse;
import com.learn.dto.RegisterRequest;
import com.learn.dto.UserResponse;
import com.learn.entity.User;
import com.learn.exception.BusinessException;
import com.learn.repository.UserRepository;
import com.learn.security.JwtTokenProvider;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 认证Service
 */
@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    /**
     * 用户注册
     */
    public UserResponse register(RegisterRequest request) {
        // 检查用户名是否已存在
        User existUser = userRepository.findByUsername(request.getUsername());
        if (existUser != null) {
            throw new BusinessException(400, "用户名已存在");
        }
        // 检查邮箱是否已存在
        existUser = userRepository.findByEmail(request.getEmail());
        if (existUser != null) {
            throw new BusinessException(400, "邮箱已存在");
        }

        // 转换DTO到实体
        User user = new User();
        BeanUtils.copyProperties(request, user);
        // 密码加密存储，BCrypt是不可逆哈希加密
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        // 默认角色是USER，不需要设置，实体类有默认值

        // 保存用户
        user = userRepository.save(user);

        // 转换为响应DTO返回
        return convertToUserResponse(user);
    }

    /**
     * 用户登录
     */
    public LoginResponse login(LoginRequest request) {
        // 根据用户名查用户
        User user = userRepository.findByUsername(request.getUsername());
        if (user == null) {
            throw new BusinessException(401, "用户名或密码错误");
        }

        // 验证密码是否正确：明文密码和数据库里的密文比较
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(401, "用户名或密码错误");
        }

        // 生成JWT Token
        String token = jwtTokenProvider.generateToken(user.getUsername(), user.getRole());

        // 构造响应
        UserResponse userResponse = convertToUserResponse(user);
        return new LoginResponse(token, userResponse);
    }

    /**
     * 获取当前登录用户信息
     */
    public UserResponse getCurrentUser() {
        // 从Security上下文里获取当前登录用户名
        String username = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        // 根据用户名查用户
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new BusinessException(401, "用户不存在");
        }
        return convertToUserResponse(user);
    }

    /**
     * 实体转换为响应DTO
     */
    private UserResponse convertToUserResponse(User user) {
        UserResponse response = new UserResponse();
        BeanUtils.copyProperties(user, response);
        return response;
    }
}
