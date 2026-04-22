package com.learn.common;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 统一API响应结构，所有接口返回都用这个格式
 * @param <T> 响应数据的类型
 */
@Data
@Accessors(chain = true) // 开启链式调用，支持result.setCode(200).setMessage("成功")这种写法
public class Result<T> {
    /**
     * 响应状态码：200成功，400参数错误，401未登录，403无权限，404资源不存在，500服务器错误
     */
    private Integer code;

    /**
     * 响应提示消息
     */
    private String message;

    /**
     * 响应数据
     */
    private T data;

    /**
     * 是否成功
     */
    private Boolean success;

    // ============= 成功响应静态方法 =============
    /**
     * 成功响应：无数据，默认提示
     */
    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("操作成功");
        result.setSuccess(true);
        return result;
    }

    /**
     * 成功响应：带数据
     */
    public static <T> Result<T> success(T data) {
        return Result.<T>success().setData(data);
    }

    /**
     * 成功响应：自定义提示+带数据
     */
    public static <T> Result<T> success(String message, T data) {
        return Result.<T>success().setMessage(message).setData(data);
    }

    // ============= 失败响应静态方法 =============
    /**
     * 失败响应：自定义提示消息，默认错误码500
     */
    public static <T> Result<T> error(String message) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMessage(message);
        result.setSuccess(false);
        return result;
    }

    /**
     * 失败响应：自定义错误码+提示消息
     */
    public static <T> Result<T> error(Integer code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        result.setSuccess(false);
        return result;
    }
}
