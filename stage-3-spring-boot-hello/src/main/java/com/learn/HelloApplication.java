package com.learn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 启动主类，是项目的入口
 * @SpringBootApplication 是组合注解，包含：
 * 1. @Configuration：标记为配置类
 * 2. @EnableAutoConfiguration：开启自动配置，Spring Boot 会自动根据依赖配置项目
 * 3. @ComponentScan：自动扫描当前包及子包下的 Spring 组件
 */
@SpringBootApplication
public class HelloApplication {
    public static void main(String[] args) {
        // 启动 Spring Boot 应用
        SpringApplication.run(HelloApplication.class, args);
    }
}
