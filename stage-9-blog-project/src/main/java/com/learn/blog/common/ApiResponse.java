package com.learn.blog.common;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 统一API响应结构
 */
@Data
@Accessors(chain = true)
public class ApiResponse<T> {
    private Integer code;
    private String message;
    private T data;
    private Boolean success;

    public static <T> ApiResponse<T> success() {
        ApiResponse<T> result = new ApiResponse<>();
        result.setCode(200);
        result.setMessage("操作成功");
        result.setSuccess(true);
        return result;
    }

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>success().setData(data);
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>success().setMessage(message).setData(data);
    }

    public static <T> ApiResponse<T> error(String message) {
        ApiResponse<T> result = new ApiResponse<>();
        result.setCode(500);
        result.setMessage(message);
        result.setSuccess(false);
        return result;
    }

    public static <T> ApiResponse<T> error(Integer code, String message) {
        ApiResponse<T> result = new ApiResponse<>();
        result.setCode(code);
        result.setMessage(message);
        result.setSuccess(false);
        return result;
    }
}
