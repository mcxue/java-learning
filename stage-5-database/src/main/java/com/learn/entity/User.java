package com.learn.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * User实体类，对应数据库user表
 * @Entity 表示这是一个JPA实体类，会自动映射到数据库表
 */
@Data
@Entity
@Table(name = "t_user", uniqueConstraints = {
        @UniqueConstraint(columnNames = "username"),
        @UniqueConstraint(columnNames = "email")
}) // 自定义表名，设置唯一约束：用户名和邮箱唯一
public class User {
    /**
     * 主键ID
     * @Id 表示主键
     * @GeneratedValue 主键生成策略，IDENTITY表示自增
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 用户名，唯一，非空
     */
    @Column(nullable = false, length = 20)
    private String username;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 邮箱，唯一，非空
     */
    @Column(nullable = false, length = 50)
    private String email;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
