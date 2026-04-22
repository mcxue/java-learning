package com.learn.service;

import com.learn.dto.CreateUserRequest;
import com.learn.dto.UserResponse;
import com.learn.entity.User;
import com.learn.exception.BusinessException;
import com.learn.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.BeanUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * UserService单元测试
 * @ExtendWith(MockitoExtension.class) 启用Mockito注解支持
 * 单元测试：不启动Spring容器，只测试Service层逻辑，依赖的Repository用Mockito模拟
 */
@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    /**
     * 模拟UserRepository依赖，@Mock注解会创建一个Mock对象
     */
    @Mock
    private UserRepository userRepository;

    /**
     * 要测试的UserService，@InjectMocks注解会把上面的Mock对象注入进去
     */
    @InjectMocks
    private UserService userService;

    /**
     * 测试创建用户成功场景
     */
    @Test
    public void testCreateUserSuccess() {
        // 1. 准备测试数据
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("张三");
        request.setPassword("123456");
        request.setAge(25);
        request.setEmail("zhangsan@example.com");
        request.setPhone("13800138000");

        User savedUser = new User();
        BeanUtils.copyProperties(request, savedUser);
        savedUser.setId(1L);
        savedUser.setCreateTime(LocalDateTime.now());
        savedUser.setUpdateTime(LocalDateTime.now());

        // 2. 模拟Repository方法的返回值
        // 当调用findByUsername("张三")时，返回null（用户不存在）
        when(userRepository.findByUsername(request.getUsername())).thenReturn(null);
        // 当调用findByEmail("zhangsan@example.com")时，返回null
        when(userRepository.findByEmail(request.getEmail())).thenReturn(null);
        // 当调用findByPhone("13800138000")时，返回null
        when(userRepository.findByPhone(request.getPhone())).thenReturn(null);
        // 当调用save方法时，返回我们准备好的savedUser
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        // 3. 调用要测试的方法
        UserResponse response = userService.createUser(request);

        // 4. 断言结果是否符合预期
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("张三", response.getUsername());
        assertEquals(25, response.getAge());
        assertEquals("zhangsan@example.com", response.getEmail());
        assertEquals("13800138000", response.getPhone());
        assertNotNull(response.getCreateTime());
        assertNotNull(response.getUpdateTime());

        // 5. 验证Repository的方法是否被正确调用
        verify(userRepository, times(1)).findByUsername(request.getUsername());
        verify(userRepository, times(1)).findByEmail(request.getEmail());
        verify(userRepository, times(1)).findByPhone(request.getPhone());
        verify(userRepository, times(1)).save(any(User.class));
    }

    /**
     * 测试创建用户失败场景：用户名已存在
     */
    @Test
    public void testCreateUserUsernameExist() {
        // 1. 准备测试数据
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("张三");
        request.setPassword("123456");
        request.setAge(25);
        request.setEmail("zhangsan@example.com");

        User existUser = new User();
        existUser.setId(1L);
        existUser.setUsername("张三");

        // 2. 模拟Repository返回已存在的用户
        when(userRepository.findByUsername(request.getUsername())).thenReturn(existUser);

        // 3. 调用方法，断言会抛出BusinessException
        BusinessException exception = assertThrows(BusinessException.class, () -> {
            userService.createUser(request);
        });

        // 4. 断言异常信息是否正确
        assertEquals(400, exception.getCode());
        assertEquals("用户名已存在", exception.getMessage());

        // 5. 验证Repository方法调用情况：save方法没有被调用
        verify(userRepository, never()).save(any(User.class));
    }

    /**
     * 测试根据ID查询用户成功场景
     */
    @Test
    public void testGetUserByIdSuccess() {
        // 1. 准备测试数据
        Long userId = 1L;
        User user = new User();
        user.setId(userId);
        user.setUsername("张三");
        user.setAge(25);
        user.setEmail("zhangsan@example.com");
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());

        // 2. 模拟Repository返回用户
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // 3. 调用方法
        UserResponse response = userService.getUserById(userId);

        // 4. 断言结果
        assertNotNull(response);
        assertEquals(userId, response.getId());
        assertEquals("张三", response.getUsername());
        assertEquals(25, response.getAge());
    }

    /**
     * 测试根据ID查询用户失败场景：用户不存在
     */
    @Test
    public void testGetUserByIdNotFound() {
        // 1. 准备测试数据
        Long userId = 999L;

        // 2. 模拟Repository返回空
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // 3. 调用方法，断言抛出异常
        BusinessException exception = assertThrows(BusinessException.class, () -> {
            userService.getUserById(userId);
        });

        // 4. 断言异常信息
        assertEquals(404, exception.getCode());
        assertEquals("用户不存在", exception.getMessage());
    }

    /**
     * 测试查询所有用户
     */
    @Test
    public void testListUsers() {
        // 1. 准备测试数据
        User user1 = new User();
        user1.setId(1L);
        user1.setUsername("张三");
        user1.setAge(25);

        User user2 = new User();
        user2.setId(2L);
        user2.setUsername("李四");
        user2.setAge(30);

        List<User> userList = List.of(user1, user2);

        // 2. 模拟Repository返回用户列表
        when(userRepository.findAll()).thenReturn(userList);

        // 3. 调用方法
        List<UserResponse> responseList = userService.listUsers();

        // 4. 断言结果
        assertNotNull(responseList);
        assertEquals(2, responseList.size());
        assertEquals("张三", responseList.get(0).getUsername());
        assertEquals("李四", responseList.get(1).getUsername());
    }

    /**
     * 测试删除用户成功
     */
    @Test
    public void testDeleteUserSuccess() {
        // 1. 准备测试数据
        Long userId = 1L;

        // 2. 模拟用户存在
        when(userRepository.existsById(userId)).thenReturn(true);
        doNothing().when(userRepository).deleteById(userId);

        // 3. 调用方法，没有异常就是成功
        assertDoesNotThrow(() -> userService.deleteUser(userId));

        // 4. 验证方法调用
        verify(userRepository, times(1)).existsById(userId);
        verify(userRepository, times(1)).deleteById(userId);
    }

    /**
     * 测试删除用户失败：用户不存在
     */
    @Test
    public void testDeleteUserNotFound() {
        // 1. 准备测试数据
        Long userId = 999L;

        // 2. 模拟用户不存在
        when(userRepository.existsById(userId)).thenReturn(false);

        // 3. 调用方法，断言抛出异常
        BusinessException exception = assertThrows(BusinessException.class, () -> {
            userService.deleteUser(userId);
        });

        // 4. 断言异常信息
        assertEquals(404, exception.getCode());
        assertEquals("用户不存在", exception.getMessage());

        // 5. 验证delete方法没有被调用
        verify(userRepository, never()).deleteById(userId);
    }
}
