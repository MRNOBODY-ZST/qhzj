package cn.edu.shmtu.qhzj.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.Map;
import java.util.UUID;

@Slf4j
public class JWTUtils {

//    private static final String JWT_SECRET = UUID.randomUUID().toString();
    private static final String JWT_SECRET = "123";

    public static String encode(Map<String, Object> claims) {
        log.info(JWT_SECRET);
        return JWT.create()
                .withClaim("claims", claims)
                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .sign(Algorithm.HMAC512(JWT_SECRET));
    }

    public static Map<String, Object> decode(String token) {
        return JWT.require(Algorithm.HMAC512(JWT_SECRET))
                .build()
                .verify(token)
                .getClaim("claims")
                .asMap();
    }
}
