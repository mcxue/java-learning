package com.learn.repository;

import com.learn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 用户Repository，继承JpaRepository自动拥有CRUD等方法
 */
public interface UserRepository extends JpaRepository<User, Long> {
    /**
     * 根据用户名查询用户
     */
    User findByUsername(String username);

    /**
     * 根据邮箱查询用户
     */
    User findByEmail(String email);

    /**
     * 根据手机号查询用户
     */
    User findByPhone(String phone);
}
