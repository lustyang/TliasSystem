package com.ecjtu.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;
import java.util.Map;

public class JwtUtils {

    private static final String SECRET_KEY = "aHVhZG9uZ2ppYW90b25nZGF4dWUtZWNqdHUtbHVzdHlhbmc=";//huadongjiaotongdaxue-ecjtu-lustyang
    //把base64字符串转成SecretKey
    private static final SecretKey KEY = Keys.hmacShaKeyFor(Base64.getDecoder().decode(SECRET_KEY));

    private static final long EXPIRATION_TIME = 3600 * 1000;// 1 hour

    /**
     * 生成JWT令牌
     */
    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .claims(claims)
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(KEY)
                .compact();
    }

    /**
     * 解析JWT令牌
     */
    public static Map<String, Object> parseToken(String token) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
