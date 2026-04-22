package com.learn.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learn.dto.CreateUserRequest;
import com.learn.dto.UserResponse;
import com.learn.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * UserController集成测试
 * @SpringBootTest 启动Spring容器
 * @AutoConfigureMockMvc 自动配置MockMvc，用于模拟HTTP请求
 * 集成测试：启动Spring容器，测试Controller层接口，依赖的Service层可以用@MockBean模拟
 */
@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {
    /**
     * MockMvc用于模拟发送HTTP请求
     */
    @Autowired
    private MockMvc mockMvc;

    /**
     * ObjectMapper用于JSON和对象之间的转换
     */
    @Autowired
    private ObjectMapper objectMapper;

    /**
     * 模拟UserService，@MockBean会替换Spring容器中的真实UserService
     */
    @MockBean
    private UserService userService;

    /**
     * 测试创建用户成功场景：POST /api/users
     */
    @Test
    public void testCreateUserSuccess() throws Exception {
        // 1. 准备测试数据
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("张三");
        request.setPassword("123456");
        request.setAge(25);
        request.setEmail("zhangsan@example.com");
        request.setPhone("13800138000");

        UserResponse response = new UserResponse();
        response.setId(1L);
        response.setUsername("张三");
        response.setAge(25);
        response.setEmail("zhangsan@example.com");
        response.setPhone("13800138000");
        response.setCreateTime(LocalDateTime.now());
        response.setUpdateTime(LocalDateTime.now());

        // 2. 模拟Service层方法返回值
        when(userService.createUser(any(CreateUserRequest.class))).thenReturn(response);

        // 3. 模拟发送POST请求，校验返回结果
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk()) // 期望状态码200
                .andExpect(jsonPath("$.code").value(200)) // 期望返回的code是200
                .andExpect(jsonPath("$.message").value("创建成功")) // 期望message正确
                .andExpect(jsonPath("$.success").value(true)) // 期望success是true
                .andExpect(jsonPath("$.data.id").value(1L)) // 期望返回的用户id是1
                .andExpect(jsonPath("$.data.username").value("张三")); // 期望用户名正确
    }

    /**
     * 测试创建用户失败场景：参数校验失败（用户名太短）
     */
    @Test
    public void testCreateUserParamInvalid() throws Exception {
        // 1. 准备测试数据：用户名长度只有1，不符合要求
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("张"); // 长度1，不符合2-20的要求
        request.setPassword("12345"); // 长度5，不符合6-20的要求
        request.setAge(150); // 超过最大120
        request.setEmail("zhangsan"); // 邮箱格式不正确
        request.setPhone("123"); // 手机号格式不正确

        // 2. 发送请求，校验返回的参数校验错误
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk()) // 因为我们全局异常处理返回的是200状态码，code字段是400
                .andExpect(jsonPath("$.code").value(400)) // 期望code是400
                .andExpect(jsonPath("$.message").value("参数校验失败")) // 期望message正确
                .andExpect(jsonPath("$.success").value(false)) // 期望success是false
                .andExpect(jsonPath("$.data.username").value("用户名长度必须在2-20个字符之间")) // 校验用户名错误
                .andExpect(jsonPath("$.data.password").value("密码长度必须在6-20个字符之间")) // 校验密码错误
                .andExpect(jsonPath("$.data.age").value("年龄不能超过120岁")) // 校验年龄错误
                .andExpect(jsonPath("$.data.email").value("邮箱格式不正确")) // 校验邮箱错误
                .andExpect(jsonPath("$.data.phone").value("手机号格式不正确")); // 校验手机号错误
    }

    /**
     * 测试根据ID查询用户成功场景：GET /api/users/{id}
     */
    @Test
    public void testGetUserByIdSuccess() throws Exception {
        // 1. 准备测试数据
        Long userId = 1L;
        UserResponse response = new UserResponse();
        response.setId(userId);
        response.setUsername("张三");
        response.setAge(25);
        response.setEmail("zhangsan@example.com");

        // 2. 模拟Service返回
        when(userService.getUserById(userId)).thenReturn(response);

        // 3. 发送GET请求，校验结果
        mockMvc.perform(get("/api/users/{id}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").value(userId))
                .andExpect(jsonPath("$.data.username").value("张三"));
    }

    /**
     * 测试查询用户列表成功场景：GET /api/users
     */
    @Test
    public void testListUsersSuccess() throws Exception {
        // 1. 准备测试数据
        UserResponse user1 = new UserResponse();
        user1.setId(1L);
        user1.setUsername("张三");
        user1.setAge(25);

        UserResponse user2 = new UserResponse();
        user2.setId(2L);
        user2.setUsername("李四");
        user2.setAge(30);

        List<UserResponse> userList = List.of(user1, user2);

        // 2. 模拟Service返回
        when(userService.listUsers()).thenReturn(userList);

        // 3. 发送请求，校验结果
        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].username").value("张三"))
                .andExpect(jsonPath("$.data[1].username").value("李四"));
    }

    /**
     * 测试删除用户成功场景：DELETE /api/users/{id}
     */
    @Test
    public void testDeleteUserSuccess() throws Exception {
        // 1. 准备测试数据
        Long userId = 1L;

        // 2. 模拟Service方法没有返回值，不需要thenReturn

        // 3. 发送DELETE请求，校验结果
        mockMvc.perform(delete("/api/users/{id}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andExpect(jsonPath("$.message").value("删除成功"))
                .andExpect(jsonPath("$.success").value(true));
    }
}
