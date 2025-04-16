package org.example.pharmacyproject.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

import static java.security.KeyRep.Type.SECRET;

@Service
public class JwtService {
    // This class is responsible for generating and validating JWT tokens.
    // It will use a secret key to sign the tokens and will also handle token expiration.
    // The actual implementation of JWT generation and validation would go here.
    // For now, we can just create a placeholder method.

    private final long TOKEN_VALIDITY_MILLIS = 1000 * 60 * 60;// 1 hour

    private  final String SECRET="bcbckasbclusdbclsblckbknslzbcnlksdbcfesgifridvh";

    public String generateToken(String username) {
        var now =System.currentTimeMillis();

        var token=Jwts.builder()
                .subject(username)//can be id
                .claim("role", "user")
                .issuedAt(new Date(now))
                .expiration(new Date(now + TOKEN_VALIDITY_MILLIS))
                .signWith(generateKey())
                .compact();

        return token;

    }

    private SecretKey generateKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }








}
