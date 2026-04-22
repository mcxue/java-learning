package com.learn.exception;

import com.learn.common.Result;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理器，捕获所有Controller层抛出的异常，统一返回Result格式
 * @RestControllerAdvice 组合了@ControllerAdvice和@ResponseBody，自动把返回值转成JSON
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理参数校验失败异常：当@Valid注解校验DTO参数失败时会抛出这个异常
     * 返回400状态码，和每个字段的错误信息，方便前端显示表单错误提示
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Map<String, String>> handleValidationException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        // 遍历所有字段错误，把字段名和错误消息放进Map
        e.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        // 返回400状态码，参数校验失败提示，和错误详情
        return Result.<Map<String, String>>error(400, "参数校验失败").setData(errors);
    }

    /**
     * 处理自定义业务异常：业务逻辑校验失败时抛出这个异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        return Result.error(e.getCode(), e.getMessage());
    }

    /**
     * 处理其他所有异常：兜底处理，避免把服务器的敏感信息返回给前端
     */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        // 打印异常堆栈，方便排查问题
        e.printStackTrace();
        return Result.error("系统异常，请稍后重试");
    }
}
