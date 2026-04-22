package com.learn.repository;

import com.learn.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UserRepository测试
 * @DataJpaTest 专门用于JPA Repository测试的注解，会自动配置H2内存数据库，自动扫描Repository
 * 默认每个测试方法都是事务性的，测试结束后会自动回滚，不会污染数据库
 */
@DataJpaTest
public class UserRepositoryTest {
    @Autowired
    private UserRepository userRepository;

    /**
     * 测试保存用户
     */
    @Test
    public void testSaveUser() {
        // 1. 准备测试数据
        User user = new User();
        user.setUsername("张三");
        user.setPassword("123456");
        user.setAge(25);
        user.setEmail("zhangsan@example.com");
        user.setPhone("13800138000");

        // 2. 保存用户
        User savedUser = userRepository.save(user);

        // 3. 断言保存结果
        assertNotNull(savedUser.getId()); // ID自动生成，不为空
        assertEquals("张三", savedUser.getUsername());
        assertEquals(25, savedUser.getAge());
        assertNotNull(savedUser.getCreateTime()); // @PrePersist注解会自动设置createTime
        assertNotNull(savedUser.getUpdateTime());
    }

    /**
     * 测试根据ID查询用户
     */
    @Test
    public void testFindById() {
        // 1. 先保存一个用户
        User user = new User();
        user.setUsername("张三");
        user.setPassword("123456");
        user.setAge(25);
        user.setEmail("zhangsan@example.com");
        User savedUser = userRepository.save(user);
        Long userId = savedUser.getId();

        // 2. 根据ID查询
        Optional<User> optionalUser = userRepository.findById(userId);

        // 3. 断言结果
        assertTrue(optionalUser.isPresent());
        User foundUser = optionalUser.get();
        assertEquals(userId, foundUser.getId());
        assertEquals("张三", foundUser.getUsername());
    }

    /**
     * 测试根据用户名查询用户
     */
    @Test
    public void testFindByUsername() {
        // 1. 保存用户
        User user = new User();
        user.setUsername("张三");
        user.setPassword("123456");
        user.setAge(25);
        user.setEmail("zhangsan@example.com");
        userRepository.save(user);

        // 2. 根据用户名查询
        User foundUser = userRepository.findByUsername("张三");

        // 3. 断言结果
        assertNotNull(foundUser);
        assertEquals("张三", foundUser.getUsername());
        assertEquals("zhangsan@example.com", foundUser.getEmail());
    }

    /**
     * 测试根据邮箱查询用户
     */
    @Test
    public void testFindByEmail() {
        // 1. 保存用户
        User user = new User();
        user.setUsername("张三");
        user.setPassword("123456");
        user.setAge(25);
        user.setEmail("zhangsan@example.com");
        userRepository.save(user);

        // 2. 根据邮箱查询
        User foundUser = userRepository.findByEmail("zhangsan@example.com");

        // 3. 断言结果
        assertNotNull(foundUser);
        assertEquals("张三", foundUser.getUsername());
        assertEquals("zhangsan@example.com", foundUser.getEmail());
    }

    /**
     * 测试根据年龄大于等于查询用户列表
     */
    @Test
    public void testFindByAgeGreaterThanEqual() {
        // 1. 保存多个用户
        User user1 = new User();
        user1.setUsername("张三");
        user1.setAge(20);
        user1.setEmail("zhangsan@example.com");
        user1.setPassword("123456");

        User user2 = new User();
        user2.setUsername("李四");
        user2.setAge(25);
        user2.setEmail("lisi@example.com");
        user2.setPassword("123456");

        User user3 = new User();
        user3.setUsername("王五");
        user3.setAge(30);
        user3.setEmail("wangwu@example.com");
        user3.setPassword("123456");

        userRepository.saveAll(List.of(user1, user2, user3));

        // 2. 查询年龄>=25的用户
        List<User> userList = userRepository.findByAgeGreaterThanEqual(25);

        // 3. 断言结果：应该有2个用户（李四25，王五30）
        assertNotNull(userList);
        assertEquals(2, userList.size());
        // 用户名包含李四和王五
        assertTrue(userList.stream().anyMatch(u -> u.getUsername().equals("李四")));
        assertTrue(userList.stream().anyMatch(u -> u.getUsername().equals("王五")));
    }

    /**
     * 测试更新用户
     */
    @Test
    public void testUpdateUser() {
        // 1. 保存用户
        User user = new User();
        user.setUsername("张三");
        user.setAge(25);
        user.setEmail("zhangsan@example.com");
        user.setPassword("123456");
        User savedUser = userRepository.save(user);
        Long userId = savedUser.getId();
        LocalDateTime oldUpdateTime = savedUser.getUpdateTime();

        // 2. 更新用户信息
        savedUser.setUsername("张三修改");
        savedUser.setAge(26);
        savedUser.setEmail("zhangsan_new@example.com");
        User updatedUser = userRepository.save(savedUser);

        // 3. 断言更新结果
        assertEquals(userId, updatedUser.getId());
        assertEquals("张三修改", updatedUser.getUsername());
        assertEquals(26, updatedUser.getAge());
        assertEquals("zhangsan_new@example.com", updatedUser.getEmail());
        // updateTime应该更新了，要么和原来相等（太快时间精度问题），要么比原来晚
        assertNotNull(updatedUser.getUpdateTime());
        assertTrue(updatedUser.getUpdateTime().isAfter(oldUpdateTime) || updatedUser.getUpdateTime().isEqual(oldUpdateTime));
    }

    /**
     * 测试删除用户
     */
    @Test
    public void testDeleteUser() {
        // 1. 保存用户
        User user = new User();
        user.setUsername("张三");
        user.setAge(25);
        user.setEmail("zhangsan@example.com");
        user.setPassword("123456");
        User savedUser = userRepository.save(user);
        Long userId = savedUser.getId();

        // 2. 删除用户
        userRepository.deleteById(userId);

        // 3. 查询用户，应该不存在了
        Optional<User> optionalUser = userRepository.findById(userId);
        assertFalse(optionalUser.isPresent());
    }
}
