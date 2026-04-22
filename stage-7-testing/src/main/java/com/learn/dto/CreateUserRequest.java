package com.learn.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * 创建用户请求DTO，所有字段都加了校验注解
 * 校验规则会在Controller层通过@Valid注解触发
 */
@Data
public class CreateUserRequest {
    /**
     * 用户名：非空，长度2-20
     */
    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 20, message = "用户名长度必须在2-20个字符之间")
    private String username;

    /**
     * 密码：非空，长度6-20
     */
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度必须在6-20个字符之间")
    private String password;

    /**
     * 年龄：非空，范围1-120
     */
    @NotNull(message = "年龄不能为空")
    @Min(value = 1, message = "年龄不能小于1岁")
    @Max(value = 120, message = "年龄不能超过120岁")
    private Integer age;

    /**
     * 邮箱：非空，格式正确
     */
    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    private String email;

    /**
     * 手机号：正则校验格式
     */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;
}
