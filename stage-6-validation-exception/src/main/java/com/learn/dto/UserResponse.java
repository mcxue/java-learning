package com.learn.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户响应DTO，返回给前端的用户信息，不包含敏感字段（比如密码）
 */
@Data
public class UserResponse {
    private Long id;
    private String username;
    private Integer age;
    private String email;
    private String phone;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
