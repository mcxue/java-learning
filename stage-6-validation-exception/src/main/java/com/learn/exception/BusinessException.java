package com.learn.exception;

/**
 * 自定义业务异常，用于处理业务逻辑错误
 * 继承RuntimeException，这样Spring事务会自动回滚
 */
public class BusinessException extends RuntimeException {
    /**
     * 错误码
     */
    private Integer code;

    /**
     * 构造方法：默认错误码500
     * @param message 错误消息
     */
    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }

    /**
     * 构造方法：自定义错误码和消息
     * @param code 错误码
     * @param message 错误消息
     */
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public Integer getCode() {
        return code;
    }
}
