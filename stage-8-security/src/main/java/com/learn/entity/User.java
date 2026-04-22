package com.learn.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户实体类
 */
@Data
@Entity
@Table(name = "t_user", uniqueConstraints = {
        @UniqueConstraint(columnNames = "username"),
        @UniqueConstraint(columnNames = "email")
})
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 用户名，唯一
     */
    @Column(nullable = false, length = 20)
    private String username;

    /**
     * 密码，加密存储
     */
    @Column(nullable = false, length = 100)
    private String password;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 邮箱，唯一
     */
    @Column(nullable = false, length = 50)
    private String email;

    /**
     * 手机号
     */
    @Column(length = 11)
    private String phone;

    /**
     * 用户角色：USER普通用户，ADMIN管理员
     */
    @Column(nullable = false, length = 10)
    private String role = "USER";

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    @PrePersist
    protected void onCreate() {
        this.createTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updateTime = LocalDateTime.now();
    }
}
