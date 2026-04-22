package com.learn.controller;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

/**
 * REST 控制器，处理 HTTP 请求
 * @RestController 是组合注解，包含：
 * 1. @Controller：标记为 Spring MVC 控制器
 * 2. @ResponseBody：所有方法返回值直接作为 HTTP 响应体（默认序列化为 JSON）
 */
@RestController
@RequestMapping("/api") // 统一前缀，所有接口都以 /api 开头
public class HelloController {

    /**
     * GET 请求接口，无参数
     * 访问地址：GET http://localhost:8080/api/hello
     */
    @GetMapping("/hello")
    public Map<String, Object> hello() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "Hello Spring Boot!");
        result.put("success", true);
        return result;
    }

    /**
     * GET 请求接口，路径参数
     * 访问地址：GET http://localhost:8080/api/hello/张三
     */
    @GetMapping("/hello/{name}")
    public Map<String, Object> helloWithName(@PathVariable String name) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "Hello " + name + "!");
        result.put("success", true);
        return result;
    }

    /**
     * GET 请求接口，查询参数
     * 访问地址：GET http://localhost:8080/api/greet?name=张三&age=20
     */
    @GetMapping("/greet")
    public Map<String, Object> greet(
            @RequestParam String name,
            @RequestParam(defaultValue = "18") Integer age
    ) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "你好 " + name + "，你今年 " + age + " 岁啦！");
        result.put("data", Map.of("name", name, "age", age));
        result.put("success", true);
        return result;
    }
}
