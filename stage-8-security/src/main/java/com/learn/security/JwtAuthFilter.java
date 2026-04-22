package com.learn.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learn.common.Result;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * JWT认证过滤器：在每个请求前验证Token
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            // 从请求头获取Token
            String authHeader = request.getHeader("Authorization");
            String token = null;
            String username = null;
            String role = null;

            // 验证Token格式：Bearer <token>
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                token = authHeader.substring(7);
                // 验证Token有效性，无效会抛出异常
                jwtTokenProvider.validateToken(token);
                // 解析用户名和角色
                username = jwtTokenProvider.getUsernameFromToken(token);
                role = jwtTokenProvider.getRoleFromToken(token);
            }

            // 如果Token有效，并且SecurityContext里没有用户信息，就设置用户信息
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // 创建认证信息，角色前面要加ROLE_前缀，Spring Security要求的
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        username,
                        null,
                        Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role))
                );
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                // 设置到Security上下文里，后面的接口就能拿到当前登录用户
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }

            // 继续执行后续的过滤器
            filterChain.doFilter(request, response);
        } catch (RuntimeException e) {
            // Token验证失败，返回401错误
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setCharacterEncoding("UTF-8");
            Result<Void> errorResult = Result.error(401, e.getMessage());
            response.getWriter().write(objectMapper.writeValueAsString(errorResult));
        }
    }
}
