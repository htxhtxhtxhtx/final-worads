package com.bytebroad.ai.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtil {

    // ✅ 使用 ≥32字节的Base64密钥
    private final String SECRET_KEY = Base64.getEncoder()
            .encodeToString("ThisIsAReallyStrongKeyForJWT@2025!".getBytes());

    private Key getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes); // 自动验证长度
    }

    /** 生成 Token */
    public String generateToken(String userId) {
        long expirationMillis = 24 * 60 * 60 * 1000; // 24 小时
        return Jwts.builder()
                .setSubject(userId)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationMillis))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /** 解析 Token */
    public String extractUserId(String token) {
        System.out.println("Raw Token => " + token);
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token.replace("Bearer ", ""))
                    .getBody();
            return claims.getSubject();
        } catch (ExpiredJwtException e) {
            throw new RuntimeException("Token已过期");
        } catch (JwtException e) {
            throw new RuntimeException("Token解析失败: " + e.getMessage());

        }

    }
}