package com.example.adapter.auth;

import com.example.application.auth.port.out.TokenProviderPort;
import com.example.domain.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class TokenProviderAdapter implements TokenProviderPort {

    @Value("${todo-app.security.jwt.secret-key}")
    public String SECRET_KEY;

    @Value("${todo-app.security.jwt.expired.access-token}")
    public long EXPIRED_ACCESS_TOKEN;

    @Value("${todo-app.security.jwt.expired.refresh-token}")
    public long EXPIRED_REFRESH_TOKEN;

    public SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }
    @Override
    public String generateToken(User user, boolean isAccessToken) {

        Date now = new Date(System.currentTimeMillis());
        Date expired = now;
        if (isAccessToken) {
            expired = new Date(System.currentTimeMillis() + EXPIRED_ACCESS_TOKEN * 60 * 1000L);
        } else {
            expired = new Date(System.currentTimeMillis() + EXPIRED_REFRESH_TOKEN * 60 * 1000L);
        }

        return Jwts.builder()
                .setSubject(user.getUsername())
                .setIssuedAt(now)
                .setExpiration(expired)
                .signWith(getSecretKey())
                .compact();
    }
}
