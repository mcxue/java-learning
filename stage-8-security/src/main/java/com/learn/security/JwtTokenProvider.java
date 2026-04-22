package com.learn.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

/**
 * JWT工具类：负责生成、验证、解析Token
 */
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "jwt")
public class JwtTokenProvider {
    /**
     * JWT密钥，配置文件里读取
     */
    private String secret;

    /**
     * 过期时间，单位毫秒，配置文件里读取
     */
    private long expireInMs;

    /**
     * 生成JWT Token
     * @param username 用户名
     * @param role 用户角色
     * @return Token字符串
     */
    public String generateToken(String username, String role) {
        Date now = new Date();
        Date expireDate = new Date(now.getTime() + expireInMs);

        Key secretKey = Keys.hmacShaKeyFor(secret.getBytes());

        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(now)
                .setExpiration(expireDate)
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * 从Token中获取用户名
     * @param token Token字符串
     * @return 用户名
     */
    public String getUsernameFromToken(String token) {
        Key secretKey = Keys.hmacShaKeyFor(secret.getBytes());
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }

    /**
     * 从Token中获取用户角色
     * @param token Token字符串
     * @return 角色
     */
    public String getRoleFromToken(String token) {
        Key secretKey = Keys.hmacShaKeyFor(secret.getBytes());
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.get("role", String.class);
    }

    /**
     * 验证Token是否有效
     * @param token Token字符串
     * @return 有效返回true，无效抛出异常
     */
    public boolean validateToken(String token) {
        try {
            Key secretKey = Keys.hmacShaKeyFor(secret.getBytes());
            Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token);
            return true;
        } catch (SignatureException e) {
            throw new RuntimeException("无效的JWT签名");
        } catch (MalformedJwtException e) {
            throw new RuntimeException("无效的JWT格式");
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("JWT已过期");
        } catch (UnsupportedJwtException e) {
            throw new RuntimeException("不支持的JWT类型");
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("JWT参数为空");
        }
    }
}
