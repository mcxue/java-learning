package com.learn.config;

import com.learn.security.JwtAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security配置类
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true) // 开启方法级别的权限控制，支持@PreAuthorize注解
public class SecurityConfig {
    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    /**
     * 密码加密器，用BCrypt算法，哈希加密不可逆
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 安全配置核心
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 禁用CSRF，前后端分离用JWT不需要CSRF保护
                .csrf(csrf -> csrf.disable())
                // 禁用frame选项，方便H2控制台访问
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))
                // 配置请求拦截规则
                .authorizeHttpRequests(auth -> auth
                        // 公开接口，不需要认证
                        .requestMatchers("/auth/**", "/h2-console/**", "/error").permitAll()
                        // 其他所有接口都需要认证
                        .anyRequest().authenticated()
                )
                // 禁用session，因为JWT是无状态的，不需要session保存用户信息
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // 把JWT过滤器加在用户名密码认证过滤器之前
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * 认证管理器，登录的时候需要用到
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
