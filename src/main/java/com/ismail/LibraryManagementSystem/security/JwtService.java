package com.ismail.LibraryManagementSystem.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET =
            "ThisIsMyLibraryManagementSystemSecretKey123456789";

    private final SecretKey key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String email){

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 60
                        )
                )
                .signWith(key)
                .compact();

    }

    public String extractEmail(String token){

        return getClaims(token).getSubject();

    }

    public boolean validateToken(String token){

        return !isExpired(token);

    }

    private boolean isExpired(String token){

        return getClaims(token)
                .getExpiration()
                .before(new Date());

    }

    private Claims getClaims(String token){

        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

}