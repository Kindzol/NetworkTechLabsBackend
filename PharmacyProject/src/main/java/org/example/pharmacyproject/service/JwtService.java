package org.example.pharmacyproject.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.example.pharmacyproject.infrastucture.entity.UserEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
    // This class is responsible for generating and validating JWT tokens.
    // It will use a secret key to sign the tokens and will also handle token expiration.
    // The actual implementation of JWT generation and validation would go here.
    // For now, we can just create a placeholder method.

    @Value("${security.token.validity}")
    private long TOKEN_VALIDITY_MILLIS;

    @Value("${security.token.secret}")
    private String SECRET_KEY;

    public String createToken(UserEntity user) {
        var now =System.currentTimeMillis();

        var token=Jwts.builder()
                .subject(user.getUsername())//can be id
                .claim("id", user.getId())
                .issuedAt(new Date(now))
                .expiration(new Date(now + TOKEN_VALIDITY_MILLIS))
                .signWith(generateKey())
                .compact();

        return token;

    }

    private SecretKey generateKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }








}
